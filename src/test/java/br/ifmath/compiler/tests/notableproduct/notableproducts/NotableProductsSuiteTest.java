package br.ifmath.compiler.tests.notableproduct.notableproducts;


import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        NotableProductsRuleIdentificationTest.class,
        NotableProductsRuleApplyCorrectFormulaTest.class,
        NotableProductsRulePowerTest.class,
        NotableProductsRuleMultiplicationTest.class,
        NotableProductsRuleSortTest.class,
        NotableProductsRuleSumTest.class
})
public class NotableProductsSuiteTest {
}
