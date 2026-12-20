package demo.fw;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Reusable Selenium actions with explicit waits, so page objects stay small. */
public final class UIFoundation {
    private static final Duration WAIT = Duration.ofSeconds(15);
    private UIFoundation() {}

    private static WebDriver d() { return Driver.get(); }
    private static WebDriverWait w() { return new WebDriverWait(d(), WAIT); }

    public static WebElement visible(By by) { return w().until(ExpectedConditions.visibilityOfElementLocated(by)); }
    public static void click(By by) { w().until(ExpectedConditions.elementToBeClickable(by)).click(); }
    public static void jsClick(By by) { ((JavascriptExecutor) d()).executeScript("arguments[0].click()", visible(by)); }
    public static void type(By by, String text) { WebElement e = visible(by); e.clear(); e.sendKeys(text); }
    public static String text(By by) { return visible(by).getText().trim(); }
    public static String attr(By by, String name) { return visible(by).getAttribute(name); }
    public static boolean isDisplayed(By by) { try { return d().findElement(by).isDisplayed(); } catch (NoSuchElementException e) { return false; } }
    public static int count(By by) { return d().findElements(by).size(); }
    public static List<WebElement> all(By by) { return d().findElements(by); }
    public static void selectByText(By by, String text) { new Select(visible(by)).selectByVisibleText(text); }
    public static void scrollTo(By by) { ((JavascriptExecutor) d()).executeScript("arguments[0].scrollIntoView({block:'center'})", visible(by)); }
    public static void waitForUrlContains(String part) { w().until(ExpectedConditions.urlContains(part)); }

    /** Saves a screenshot under screenshots/ and returns its path. */
    public static String screenshot(String name) {
        try {
            File src = ((TakesScreenshot) d()).getScreenshotAs(OutputType.FILE);
            File dir = new File("screenshots"); dir.mkdirs();
            File out = new File(dir, name.replaceAll("[^A-Za-z0-9_-]", "_") + "_" + System.currentTimeMillis() + ".png");
            Files.copy(src.toPath(), out.toPath());
            return out.getPath();
        } catch (Exception e) { return null; }
    }
}
