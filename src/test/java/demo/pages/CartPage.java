package demo.pages;

import org.openqa.selenium.By;

public final class CartPage {
    public static final By lstCartItems = By.cssSelector(".cart_item");
    public static final By btnCheckout = By.id("checkout");
    private CartPage() {}
}
