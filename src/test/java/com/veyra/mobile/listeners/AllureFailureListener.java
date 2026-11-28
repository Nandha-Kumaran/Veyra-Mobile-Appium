package com.veyra.mobile.listeners;

import com.veyra.mobile.driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * On failure, attaches a screenshot and the UI hierarchy to the Allure report
 * and also writes the screenshot to target/screenshots for the CI artifact.
 * Runs before @AfterMethod, so the session is still open.
 */
public class AllureFailureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        capture(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        capture(result);
    }

    private void capture(ITestResult result) {
        if (!DriverManager.hasDriver()) {
            return;
        }
        try {
            byte[] png = DriverManager.getDriver().getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(png), "png");

            Path dir = Path.of("target", "screenshots");
            Files.createDirectories(dir);
            String name = result.getTestClass().getRealClass().getSimpleName() + "." + result.getName()
                    + "-" + System.currentTimeMillis() + ".png";
            Files.write(dir.resolve(name), png);

            String source = DriverManager.getDriver().getPageSource();
            Allure.addAttachment("UI hierarchy", "application/xml",
                    new ByteArrayInputStream(source.getBytes(StandardCharsets.UTF_8)), "xml");
        } catch (Exception e) {
            System.err.println("Could not capture failure evidence: " + e.getMessage());
        }
    }
}
