package demo.fw;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/** One HTML report per suite run; one ExtentTest per thread. */
public final class ExtentFactory {
    private static ExtentReports report;
    private static final ThreadLocal<ExtentTest> TL = new ThreadLocal<>();
    private ExtentFactory() {}

    public static synchronized void init(String file, String title) {
        if (report != null) return;
        ExtentSparkReporter sp = new ExtentSparkReporter(file);
        sp.config().setDocumentTitle(title);
        sp.config().setReportName(title);
        report = new ExtentReports();
        report.attachReporter(sp);
    }
    public static ExtentTest create(String name) { ExtentTest t = report.createTest(name); TL.set(t); return t; }
    public static ExtentTest current() { return TL.get(); }
    public static void remove(ExtentTest t) { if (report != null && t != null) report.removeTest(t); }
    public static synchronized void flush() { if (report != null) report.flush(); }
}
