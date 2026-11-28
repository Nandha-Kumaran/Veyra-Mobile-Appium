package com.veyra.mobile.listeners;

import com.veyra.mobile.config.Config;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries a failed test up to {@code retry.count} times (0 locally, 1 on CI).
 * Emulators occasionally drop a tap; a retry that passes is still reported
 * in Allure, so flakiness stays visible instead of hidden.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < Config.retryCount()) {
            attempts++;
            return true;
        }
        return false;
    }
}
