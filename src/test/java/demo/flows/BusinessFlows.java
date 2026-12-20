package demo.flows;

import demo.fw.Config;
import demo.fw.UIFoundation;
import demo.pages.*;

/** Reusable journeys built from page objects, so tests read like a story. */
public final class BusinessFlows {
    private BusinessFlows() {}

    public static void login() { LoginPage.login(Config.get("validUser"), Config.get("demoPassword")); }

    public static void addProducts(String... slugs) {
        for (String s : slugs) UIFoundation.click(InventoryPage.btnAddToCart(s));
    }

    public static void openCart() { UIFoundation.click(InventoryPage.lnkCart); }

    /** From the cart to the order summary with valid customer data. */
    public static void checkoutToSummary() {
        UIFoundation.click(CartPage.btnCheckout);
        CheckoutPage.fillCustomer("Test", "User", "641001");
    }

    public static void completeOrder() {
        checkoutToSummary();
        UIFoundation.click(CheckoutPage.btnFinish);
    }

    public static void removeProducts(String... slugs) {
        for (String s : slugs) UIFoundation.click(InventoryPage.btnRemove(s));
    }

    /** Sort option text: "Price (low to high)", "Name (Z to A)", ... */
    public static void sortBy(String optionText) { UIFoundation.selectByText(InventoryPage.dwnSort, optionText); }

    public static void logout() {
        UIFoundation.click(InventoryPage.btnMenu);
        UIFoundation.click(InventoryPage.lnkLogout);
    }

    /** Full journey: login, add items, open cart, checkout, finish. */
    public static void endToEndOrder(String... slugs) {
        login();
        addProducts(slugs);
        openCart();
        completeOrder();
    }
}
