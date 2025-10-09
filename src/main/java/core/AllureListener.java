package core;

import com.codeborne.selenide.Screenshots;
import io.qameta.allure.Allure;
import io.qameta.allure.restassured.AllureRestAssured;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

/**
 * Universal Allure listener:
 * - captures Selenide screenshots for UI tests
 * - integrates AllureRestAssured for API tests
 * - adds logs, params and dynamic descriptions
 */
public class AllureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        attachScreenshotIfUI(result);
        attachTestParameters(result);
        attachLogs(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        attachScreenshotIfUI(result);
        attachTestParameters(result);
    }

    @Override
    public void onTestStart(ITestResult result) {
        Allure.description("Test execution: " + result.getMethod().getMethodName() + " started");
    }

    // === UI Screenshots ===
    private void attachScreenshotIfUI(ITestResult result) {
        if (isUITest(result)) {
            File screenshot = Screenshots.takeScreenShotAsFile();
            if (screenshot != null && screenshot.exists()) {
                try {
                    byte[] fileContent = Files.readAllBytes(screenshot.toPath());
                    Allure.addAttachment(
                            "Screenshot - " + result.getMethod().getMethodName(),
                            "image/png",
                            new ByteArrayInputStream(fileContent),
                            ".png"
                    );
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private boolean isUITest(ITestResult result) {
        return !result.getTestClass().getName().contains("Api");
    }

    // === Attach test parameters ===
    private void attachTestParameters(ITestResult result) {
        if (result.getParameters().length > 0) {
            String params = Arrays.toString(result.getParameters());
            Allure.addAttachment("Test Parameters", "text/plain", params, ".txt");
        }
    }

    // === Attach logs ===
    private void attachLogs(ITestResult result) {
        try {
            byte[] logContent = Files.readAllBytes(Paths.get("build/logs/test.log"));
            Allure.addAttachment("Test Logs", "text/plain", new ByteArrayInputStream(logContent), ".log");
        } catch (IOException e) {
        }
    }

    // === API Logging Helper ===
    public static AllureRestAssured withAllure() {
        return new AllureRestAssured()
                .setRequestTemplate("http-request.ftl")
                .setResponseTemplate("http-response.ftl");
    }
}