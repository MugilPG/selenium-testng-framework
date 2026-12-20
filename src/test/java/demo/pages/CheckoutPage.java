package demo.pages;

import demo.fw.UIFoundation;
import org.openqa.selenium.By;

public final class CheckoutPage {
    public static final By txtFirst = By.id("first-name");
    public static final By txtLast = By.id("last-name");
    public static final By txtZip = By.id("postal-code");
    public static final By btnContinue = By.id("continue");
    public static final By btnFinish = By.id("finish");
    public static final By txtSubtotal = By.cssSelector(".summary_subtotal_label");
    public static final By txtComplete = By.cssSelector(".complete-header");
    public static final By txtError = By.cssSelector("[data-test='error']");
    private CheckoutPage() {}

    public static void fillCustomer(String first, String last, String zip) {
        UIFoundation.type(txtFirst, first);
        UIFoundation.type(txtLast, last);
        UIFoundation.type(txtZip, zip);
        UIFoundation.click(btnContinue);
    }
}
