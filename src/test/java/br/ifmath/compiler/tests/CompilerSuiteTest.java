package br.ifmath.compiler.tests;

import br.ifmath.compiler.tests.linearequation.LinearEquationSuiteTest;
import br.ifmath.compiler.tests.notableproduct.fatoration.FatorationSuiteTest;
import br.ifmath.compiler.tests.notableproduct.notableproducts.NotableProductsSuiteTest;
import br.ifmath.compiler.tests.polynomial.PolynomialSuiteTest;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        InvalidStructureErrorCaseTest.class,
        LinearEquationSuiteTest.class,
        PolynomialSuiteTest.class,
        NotableProductsSuiteTest.class,
        FatorationSuiteTest.class
})
public class CompilerSuiteTest {
}
