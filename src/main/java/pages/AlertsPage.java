package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    //Hover on SwitchTo and click Alerts
    public void openAlertsSection() {

        WebElement switchTo = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//a[normalize-space()='SwitchTo']")));

        actions.moveToElement(switchTo).perform();

        WebElement alertsLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='Alerts.html' and normalize-space()='Alerts']")));

        alertsLink.click();
    }

    // Alert with OK
    public void clickAlertWithOK() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#OKTab']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#OKTab button.btn-danger"))).click();
    }

    // Alert with OK & Cancel
    public void clickAlertWithOKCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#CancelTab']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#CancelTab button.btn-primary"))).click();
    }

    // Alert with Textbox (Prompt)
    public void clickAlertWithTextbox() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#Textbox']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#Textbox button.btn-info"))).click();
    }

    // Wait for alert
    public Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    // Get message for Confirm alert result
    public String getConfirmResultMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo"))).getText();
    }

    // Get message for Prompt alert result
    public String getPromptResultMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))).getText();
    }
}