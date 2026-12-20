package demo.pages;

import org.openqa.selenium.By;

public final class InventoryPage {
    public static final By lstItems = By.cssSelector(".inventory_item");
    public static final By txtTitle = By.cssSelector(".title");
    public static final By lnkCart = By.cssSelector(".shopping_cart_link");
    public static final By txtCartBadge = By.cssSelector(".shopping_cart_badge");
    public static final By dwnSort = By.cssSelector("[data-test='product-sort-container']");
    public static final By txtPrices = By.cssSelector(".inventory_item_price");
    public static final By btnMenu = By.id("react-burger-menu-btn");
    public static final By lnkLogout = By.id("logout_sidebar_link");
    private InventoryPage() {}

    public static By btnAddToCart(String slug) { return By.id("add-to-cart-" + slug); }
    public static By btnRemove(String slug) { return By.id("remove-" + slug); }
}
