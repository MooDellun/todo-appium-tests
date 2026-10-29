package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CreateTaskTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private final By addButton =
            AppiumBy.accessibilityId("New Task");

    private final By titleInput =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.widget.EditText\").instance(0)"
            );

    private final By descriptionInput =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.widget.EditText\").instance(1)"
            );


    private final By saveButton =
            AppiumBy.accessibilityId("Save task");

    private final By detailTitle =
            AppiumBy.xpath(
                "//android.widget.ScrollView/android.widget.TextView[1]"
                );

    private final By detailDescription =
            AppiumBy.xpath(
                "//android.widget.ScrollView/android.widget.TextView[2]"
                );

    @BeforeEach
    void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setUdid("emulator-5554")
                .setAppPackage("com.example.android.architecture.blueprints.main")
                .setAppActivity("com.example.android.architecture.blueprints.todoapp.TodoActivity")
                .setNoReset(true);

        driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options
        );

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
        void createTaskAndVerifySavedValues() {



            // 기존 Task와 구별할 수 있도록 고유한 제목 사용
            String title = "Appium-" + UUID.randomUUID().toString().substring(0, 8);
            String description = "Verify task creation and saved details.";
            if (!driver.findElements(AppiumBy.accessibilityId("Back")).isEmpty()) {
                driver.navigate().back();
            }

        // 1. 추가 화면 진입
            wait.until(
                    ExpectedConditions.elementToBeClickable(addButton)
            ).click();

            // 2. 제목과 내용 입력
            WebElement titleField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(titleInput)
            );
            titleField.clear();
            titleField.sendKeys(title);

            WebElement descriptionField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(descriptionInput)
            );
            descriptionField.clear();
            descriptionField.sendKeys(description);

            // 3. 저장
            wait.until(
                    ExpectedConditions.elementToBeClickable(saveButton)
            ).click();

            // 4. 목록에서 등록한 제목 확인
            By savedTask = AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"" + title + "\")"
            );

            WebElement task = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(savedTask)
            );

            assertEquals(title, task.getText(), "목록의 제목이 다릅니다.");

            // 5. 상세 화면에서 저장된 제목과 내용 확인
            task.click();

            String actualTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(detailTitle)
            ).getText();

            String actualDescription = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(detailDescription)
            ).getText();

            assertEquals(title, actualTitle, "저장된 제목이 다릅니다.");
            assertEquals(description, actualDescription, "저장된 내용이 다릅니다.");
        }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}