package br.ifmath.compiler.tests.linearequation;


import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        LinearEquationRuleIsolateAndSumTermsTest.class,
        LinearEquationRuleDistributiveTest.class,
        LinearEquationRuleLeastCommonMultipleTest.class,
        LinearEquationRuleCrossMultiplicationTest.class,
        LinearEquationRuleShiftSignalTest.class,
        LinearEquationRuleGeneralWithCoeficientInVariableTest.class,
        LinearEquationRuleNegativeVariableTest.class,
        LinearEquationSucessCaseTest.class
})
public class LinearEquationSuiteTest {
}
