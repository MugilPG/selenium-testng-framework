package demo.tests;

import static org.testng.Assert.*;
import demo.flows.BusinessFlows;
import demo.fw.*;
import demo.pages.*;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {
    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"smoke", "regression"})
    public void TSO001_orderCompletesWithThankYou() {
        BusinessFlows.login();
        BusinessFlows.addProducts("sauce-labs-backpack");
        BusinessFlows.openCart();
        BusinessFlows.completeOrder();
        assertEquals(UIFoundation.text(CheckoutPage.txtComplete), "Thank you for your order!");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSO002_summaryShowsItemTotal() {
        BusinessFlows.login();
        BusinessFlows.addProducts("sauce-labs-backpack");
        BusinessFlows.openCart();
        BusinessFlows.checkoutToSummary();
        assertTrue(UIFoundation.text(CheckoutPage.txtSubtotal).contains("29.99"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSO003_missingFirstNameShowsError() {
        BusinessFlows.login();
        BusinessFlows.addProducts("sauce-labs-backpack");
        BusinessFlows.openCart();
        UIFoundation.click(CartPage.btnCheckout);
        UIFoundation.click(CheckoutPage.btnContinue);
        assertTrue(UIFoundation.text(CheckoutPage.txtError).contains("First Name is required"));
    }
}
