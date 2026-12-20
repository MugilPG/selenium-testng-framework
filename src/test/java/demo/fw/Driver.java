package demo.fw;

import java.net.URL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** One WebDriver per thread, so tests can run in parallel. */
public final class Driver {
    private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();
    private Driver() {}

    public static WebDriver get() { return TL.get(); }

    /** @param mode "local" or "grid"; @param browser "chrome" or "edge"; headless comes from -Dheadless=true */
    public static WebDriver start(String mode, String browser) {
        boolean headless = Boolean.parseBoolean(String.valueOf(Config.get("headless")));
        WebDriver d;
        try {
            if ("grid".equalsIgnoreCase(mode)) {
                ChromeOptions o = new ChromeOptions();
                if (headless) o.addArguments("--headless=new");
                d = new RemoteWebDriver(new URL(Config.get("gridUrl")), o);
            } else if ("edge".equalsIgnoreCase(browser)) {
                EdgeOptions o = new EdgeOptions();
                if (headless) o.addArguments("--headless=new");
                d = new EdgeDriver(o);
            } else {
                ChromeOptions o = new ChromeOptions();
                if (headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=1366,900");
                d = new ChromeDriver(o);
            }
        } catch (Exception e) { throw new RuntimeException("Could not start browser", e); }
        d.manage().window().maximize();
        TL.set(d);
        return d;
    }

    public static void quit() {
        WebDriver d = TL.get();
        if (d != null) { d.quit(); TL.remove(); }
    }
}
