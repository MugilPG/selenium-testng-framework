package demo.fw;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import org.testng.ITestResult;
import org.testng.annotations.*;

/** Suite lifecycle: report, browser per test method, result logging, cleanup. */
public abstract class BaseTest {
    private static final AtomicInteger PASSED = new AtomicInteger(), FAILED = new AtomicInteger(), SKIPPED = new AtomicInteger();

    @BeforeSuite(alwaysRun = true)
    public void suiteStart() { ExtentFactory.init("reports/ExtentReport.html", "Selenium TestNG Framework Report"); }

    @Parameters({"mode", "browser"})
    @BeforeMethod(alwaysRun = true)
    public void start(@Optional("local") String mode, @Optional("chrome") String browser, Method m) {
        ExtentFactory.create(m.getName());
        Driver.start(mode, browser);
        Driver.get().get(Config.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void finish(ITestResult r) {
        ExtentTest t = ExtentFactory.current();
        if (r.getStatus() == ITestResult.SUCCESS) { PASSED.incrementAndGet(); t.log(Status.PASS, "Passed"); }
        else if (r.getStatus() == ITestResult.FAILURE) {
            if (r.wasRetried()) { ExtentFactory.remove(t); }
            else {
                FAILED.incrementAndGet();
                t.log(Status.FAIL, r.getThrowable());
                String shot = UIFoundation.screenshot(r.getName());
                if (shot != null) t.addScreenCaptureFromPath("../" + shot.replace('\\', '/'));
            }
        } else { SKIPPED.incrementAndGet(); t.log(Status.SKIP, "Skipped"); }
        Driver.quit();
    }

    @AfterSuite(alwaysRun = true)
    public void suiteEnd() {
        ExtentFactory.flush();
        System.out.printf("Passed: %d  Failed: %d  Skipped: %d%n", PASSED.get(), FAILED.get(), SKIPPED.get());
    }
}
