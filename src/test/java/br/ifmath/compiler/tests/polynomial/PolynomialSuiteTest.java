package br.ifmath.compiler.tests.polynomial;


import br.ifmath.compiler.tests.polynomial.addAndSub.PolynomialAddAndSubRuleGroupSimilarTermsTest;
import br.ifmath.compiler.tests.polynomial.addAndSub.PolynomialAddAndSubRuleShiftSignTest;
import br.ifmath.compiler.tests.polynomial.addAndSub.PolynomialAddAndSubRuleSortTermsTest;
import br.ifmath.compiler.tests.polynomial.multiplication.PolynomialMultiplicationRuleDistributiveTest;
import br.ifmath.compiler.tests.polynomial.multiplication.PolynomialMultiplicationRuleGroupSimilarTermsTest;
import br.ifmath.compiler.tests.polynomial.multiplication.PolynomialMultiplicationRuleMultiplicationTest;
import br.ifmath.compiler.tests.polynomial.multiplication.PolynomialMultiplicationRuleSortSimilarTermsTest;
import br.ifmath.compiler.tests.polynomial.numericValue.PolynomialRuleMultiplyNumbersTest;
import br.ifmath.compiler.tests.polynomial.numericValue.PolynomialRuleNumbersPotentiationTest;
import br.ifmath.compiler.tests.polynomial.numericValue.PolynomialRuleParenthesesOperationsTest;
import br.ifmath.compiler.tests.polynomial.numericValue.PolynomialRuleSubstituteVariableTest;
import br.ifmath.compiler.tests.polynomial.numericValue.PolynomialRuleSumNumbersTest;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        PolynomialRuleMultiplyNumbersTest.class,
        PolynomialRuleNumbersPotentiationTest.class,
        PolynomialRuleParenthesesOperationsTest.class,
        PolynomialRuleSubstituteVariableTest.class,
        PolynomialRuleSumNumbersTest.class,
        PolynomialAddAndSubRuleShiftSignTest.class,
        PolynomialAddAndSubRuleGroupSimilarTermsTest.class,
        PolynomialAddAndSubRuleSortTermsTest.class,
        PolynomialMultiplicationRuleDistributiveTest.class,
        PolynomialMultiplicationRuleGroupSimilarTermsTest.class,
        PolynomialMultiplicationRuleMultiplicationTest.class,
        PolynomialMultiplicationRuleSortSimilarTermsTest.class,
        PolynomialConcurrencyTest.class
})

public class PolynomialSuiteTest {
}
