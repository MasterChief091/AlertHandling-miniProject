package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

public class AlertTests extends BaseTest {

    @Test(priority = 1)
    public void testAlertWithOK() {
        AlertsPage page = new AlertsPage(driver);

        // Hover on SwitchTo → Click Alerts
        page.openAlertsSection();

        // Click "Alert with OK"
        page.clickAlertWithOK();

        // Check if alert popup appears
        Alert alert = page.waitForAlert();
        Assert.assertNotNull(alert, "Alert with OK did NOT appear.");

        System.out.println("Alert With OK Text: " + alert.getText());

        // Click OK
        alert.accept();
    }

    @Test(priority = 2)
    public void testAlertWithOKCancel() {
        AlertsPage page = new AlertsPage(driver);

        // Click "Alert with OK & Cancel"
        page.clickAlertWithOKCancel();

        // Check if confirm popup appears
        Alert alert = page.waitForAlert();
        Assert.assertNotNull(alert, "Confirm Alert did NOT appear.");

        System.out.println("Confirm Alert Text: " + alert.getText());

        // Click Cancel
        alert.dismiss();

        // Verify Cancel message
        String msg = page.getConfirmResultMessage();
        System.out.println("Cancel Result Message: " + msg);

        Assert.assertTrue(msg.contains("Cancel"),
                "Cancel message is incorrect.");
    }

    @Test(priority = 3)
    public void testAlertWithTextbox() {
        AlertsPage page = new AlertsPage(driver);

        // Click "Alert with Textbox"
        page.clickAlertWithTextbox();

        // Check prompt box appears
        Alert alert = page.waitForAlert();
        Assert.assertNotNull(alert, "Prompt Alert did NOT appear.");

        // Enter name
        String name = "Shoeb";
        alert.sendKeys(name);
        alert.accept();

        // Expected final message
        String expectedMessage = "Hello " + name + " How are you today";

        // Actual message
        String actualMessage = page.getPromptResultMessage();
        System.out.println("Prompt Result Message: " + actualMessage);

        // Verify complete expected message
        Assert.assertEquals(actualMessage.trim(), expectedMessage,
                "Prompt message is incorrect.");
    }
}