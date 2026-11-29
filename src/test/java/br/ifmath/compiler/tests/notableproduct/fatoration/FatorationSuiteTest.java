package br.ifmath.compiler.tests.notableproduct.fatoration;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        FatorationRuleCommonFactorTest.class,
        FatorationRuleDifferenceOfTwoSquaresTest.class,
        FatorationRuleGroupmentTest.class,
        FatorationRuleIdentificationTest.class,
        FatorationRulePerfectCubeTest.class,
        FatorationRulePerfectPolynomialTest.class,
        FatorationRuleSecondDegreeTrinomialProductTest.class
})
public class FatorationSuiteTest {
}
