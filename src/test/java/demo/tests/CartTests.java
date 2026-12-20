package demo.tests;

import static org.testng.Assert.*;
import demo.flows.BusinessFlows;
import demo.fw.*;
import demo.pages.*;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {
    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"smoke", "regression"})
    public void TSC001_addTwoItemsShowsBadgeAndCartRows() {
        BusinessFlows.login();
        BusinessFlows.addProducts("sauce-labs-backpack", "sauce-labs-bike-light");
        assertEquals(UIFoundation.text(InventoryPage.txtCartBadge), "2");
        BusinessFlows.openCart();
        assertEquals(UIFoundation.count(CartPage.lstCartItems), 2);
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSC002_removeItemClearsBadge() {
        BusinessFlows.login();
        BusinessFlows.addProducts("sauce-labs-backpack");
        UIFoundation.click(InventoryPage.btnRemove("sauce-labs-backpack"));
        assertFalse(UIFoundation.isDisplayed(InventoryPage.txtCartBadge));
    }
}
