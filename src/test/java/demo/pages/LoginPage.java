package demo.pages;

import demo.fw.UIFoundation;
import org.openqa.selenium.By;

public final class LoginPage {
    public static final By txtUser = By.id("user-name");
    public static final By txtPassword = By.id("password");
    public static final By btnLogin = By.id("login-button");
    public static final By txtError = By.cssSelector("[data-test='error']");
    private LoginPage() {}

    public static void login(String user, String pass) {
        UIFoundation.type(txtUser, user);
        UIFoundation.type(txtPassword, pass);
        UIFoundation.click(btnLogin);
    }
}
