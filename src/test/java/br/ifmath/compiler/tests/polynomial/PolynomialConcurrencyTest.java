package br.ifmath.compiler.tests.polynomial;

import br.ifmath.compiler.application.Compiler;
import br.ifmath.compiler.domain.expertsystem.AnswerType;
import br.ifmath.compiler.domain.expertsystem.IAnswer;
import br.ifmath.compiler.domain.expertsystem.Step;
import br.ifmath.compiler.domain.expertsystem.polynomial.addandsub.PolynomialAddAndSubExpertSystem;
import br.ifmath.compiler.domain.expertsystem.polynomial.classes.Monomial;
import br.ifmath.compiler.domain.expertsystem.polynomial.multiplication.PolynomialMultiplicationExpertSystem;
import br.ifmath.compiler.domain.expertsystem.polynomial.numericvalue.PolynomialNumericValueExpertSystem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Garante que análises simultâneas, cada uma com seu próprio {@link Compiler} e sistema especialista
 * (como faz o backend do IFMath a cada requisição), produzem o mesmo resultado da execução sequencial.
 */
public class PolynomialConcurrencyTest {

    private static final int THREADS = 16;
    private static final int TASKS = 600;

    private interface Analysis {
        IAnswer run() throws Exception;
    }

    private static Analysis addAndSub(final String expression) {
        return () -> new Compiler().analyse(new PolynomialAddAndSubExpertSystem(), AnswerType.BEST, expression);
    }

    private static Analysis multiplication(final String expression) {
        return () -> new Compiler().analyse(new PolynomialMultiplicationExpertSystem(), AnswerType.BEST, expression);
    }

    private static Analysis numericValue(final String expression, final Monomial... variables) {
        return () -> new Compiler().analyseNumeric(new PolynomialNumericValueExpertSystem(), AnswerType.BEST,
                new ArrayList<>(Arrays.asList(variables)), expression);
    }

    private static String describe(IAnswer answer) {
        StringBuilder sb = new StringBuilder();
        for (Step step : answer.getSteps()) {
            sb.append(step.getMathExpression()).append(" | ").append(step.getReason()).append('\n');
        }
        return sb.toString();
    }

    @Test
    @Timeout(60)
    public void concurrent_analyses_match_sequential_results() throws Exception {
        final List<String> names = Arrays.asList(
                "addAndSub (x + 2x) - (7 - 2)",
                "addAndSub (3x^3 - 3x + 8) - (2x^2 - 2x^3 - 5x + 9)",
                "addAndSub (a^3 + 2a^2 - 5) - (a^3 - a^2 - 5)",
                "multiplication 4 * 4x^2",
                "multiplication (x+1) * (x^2-x+1)",
                "multiplication (2a^2 - 7) * (-3a + 4a^3 - a^2)",
                "numericValue y + 3 [y=3]",
                "numericValue y + 5 + 10 + y - z+a [a=777,y=3,z=4]",
                "numericValue x + 2 [x=10]");
        final List<Analysis> analyses = Arrays.asList(
                addAndSub("(x + 2x) - (7 - 2)"),
                addAndSub("(3x^3 - 3x + 8) - (2x^2 - 2x^3 - 5x + 9)"),
                addAndSub("(a^3 + 2a^2 - 5) - (a^3 - a^2 - 5)"),
                multiplication("4 * 4x^2"),
                multiplication("(x+1) * (x^2-x+1)"),
                multiplication("(2a^2 - 7) * (-3a + 4a^3 - a^2)"),
                numericValue("y + 3", new Monomial("y", 3)),
                numericValue("y + 5 + 10 + y - z+a", new Monomial("a", 777), new Monomial("y", 3), new Monomial("z", 4)),
                numericValue("x + 2", new Monomial("x", 10)));

        final List<String> expected = new ArrayList<>();
        for (Analysis analysis : analyses) {
            expected.add(describe(analysis.run()));
        }

        final ConcurrentLinkedQueue<String> failures = new ConcurrentLinkedQueue<>();
        final CountDownLatch start = new CountDownLatch(1);
        final Random random = new Random(42);
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        try {
            for (int i = 0; i < TASKS; i++) {
                final int index = random.nextInt(analyses.size());
                executor.submit(() -> {
                    try {
                        start.await();
                        String actual = describe(analyses.get(index).run());
                        if (!expected.get(index).equals(actual)) {
                            failures.add(names.get(index) + ": resultado divergente\nesperado:\n"
                                    + expected.get(index) + "\nobtido:\n" + actual);
                        }
                    } catch (Throwable t) {
                        failures.add(names.get(index) + ": " + t);
                    }
                });
            }
            start.countDown();
        } finally {
            executor.shutdown();
        }
        assertTrue(executor.awaitTermination(30, TimeUnit.SECONDS), "execução concorrente não terminou");

        assertTrue(failures.isEmpty(),
                () -> failures.size() + " de " + TASKS + " análises falharam. Primeira:\n" + failures.peek());
    }
}
