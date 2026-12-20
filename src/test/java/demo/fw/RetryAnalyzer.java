package demo.fw;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/** Re-runs a failed test up to -DretryCount times (default 1). Only the final attempt stays in the report. */
public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        int max = Integer.parseInt(String.valueOf(Config.get("retryCount") == null ? "1" : Config.get("retryCount")));
        if (attempts < max) { attempts++; return true; }
        return false;
    }
}
