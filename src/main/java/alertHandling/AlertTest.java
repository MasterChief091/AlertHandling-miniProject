package alertHandling;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertTest {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();         // auto-manage ChromeDriver
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        Actions act = new Actions(driver);

        try {
            // Go to site
            driver.manage().window().maximize();
            driver.get("http://demo.automationtesting.in/Alerts.html");

            // Hover "SwitchTo" → click "Alerts"
            WebElement switchTo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[normalize-space()='SwitchTo']")));
            act.moveToElement(switchTo).perform();
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@href='Alerts.html' and normalize-space()='Alerts']"))).click();

            // ========== Alert with OK ==========
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#OKTab']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#OKTab button.btn-danger"))).click();

            Alert okAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("OK Alert: " + okAlert.getText());
            okAlert.accept();

            // ========== Alert with OK & Cancel (choose Cancel) ==========
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#CancelTab']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#CancelTab button.btn-primary"))).click();

            Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm Alert: " + confirm.getText());
            confirm.dismiss(); // click Cancel

            String confirmMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo"))).getText();
            System.out.println("Confirm Result: " + confirmMsg);

            // ========== Alert with Textbox (Prompt) ==========
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#Textbox']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#Textbox button.btn-info"))).click();

            Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
            prompt.sendKeys("Shoeb");
            prompt.accept();

            String promptMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))).getText();
            System.out.println("Prompt Result: " + promptMsg);

            System.out.println("== Done ==");
        } finally {
            driver.quit();
        }
    }
}