package demo.tests;

import static org.testng.Assert.*;
import demo.fw.*;
import demo.pages.*;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"smoke", "regression"})
    public void TSL001_validUserSeesProducts() {
        LoginPage.login(Config.get("validUser"), Config.get("demoPassword"));
        assertEquals(UIFoundation.text(InventoryPage.txtTitle), "Products");
        assertEquals(UIFoundation.count(InventoryPage.lstItems), 6);
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSL002_lockedUserSeesError() {
        LoginPage.login(Config.get("lockedUser"), Config.get("demoPassword"));
        assertTrue(UIFoundation.text(LoginPage.txtError).contains("locked out"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void TSL003_wrongPasswordSeesError() {
        LoginPage.login(Config.get("validUser"), "wrong");
        assertTrue(UIFoundation.text(LoginPage.txtError).contains("do not match"));
    }
}
