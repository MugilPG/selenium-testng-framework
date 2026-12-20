package demo.tests;

import static org.testng.Assert.*;
import demo.flows.BusinessFlows;
import demo.fw.*;
import demo.pages.*;
import org.testng.annotations.Test;

/** End-to-end tests that chain several business flows. */
public class FlowTests extends BaseTest {
    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"smoke", "regression"})
    public void TSC101_endToEndOrderShowsThankYou() {
        BusinessFlows.endToEndOrder("sauce-labs-backpack", "sauce-labs-bike-light");
        assertTrue(UIFoundation.text(CheckoutPage.txtComplete).toLowerCase().contains("thank you"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSC102_sortLowToHighShowsCheapestFirst() {
        BusinessFlows.login();
        BusinessFlows.sortBy("Price (low to high)");
        assertEquals(UIFoundation.all(InventoryPage.txtPrices).get(0).getText().trim(), "$7.99");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSC103_logoutReturnsToLogin() {
        BusinessFlows.login();
        BusinessFlows.logout();
        assertTrue(UIFoundation.isDisplayed(LoginPage.btnLogin));
    }
}
