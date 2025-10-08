package core;

import com.codeborne.selenide.Screenshots;
import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class AllureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        takeScreenshot(result);
    }

    private void takeScreenshot(ITestResult result) {
        File screenshot = Screenshots.takeScreenShotAsFile();
        if (screenshot != null && screenshot.exists()) {
            try {
                byte[] fileContent = Files.readAllBytes(screenshot.toPath());
                Allure.addAttachment(result.getMethod().getMethodName(), new ByteArrayInputStream(fileContent));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
