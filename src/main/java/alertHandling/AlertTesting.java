package alertHandling;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertTesting {
    public static void main(String[] args) {
        // Pick browser: -Dbrowser=chrome|firefox|edge (defaults to chrome)
        String browser = System.getProperty("browser", "chrome").toLowerCase();

        WebDriver driver = null;
        try {
            driver = createDriver(browser);  // <— minimal multi-browser factory
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
            Actions act = new Actions(driver);

            driver.manage().window().maximize();

            // 1) Open URL
            driver.get("http://demo.automationtesting.in/Alerts.html");
            pause(2000);
   
            // 2) Hover "SwitchTo" → click "Alerts"
            WebElement switchTo = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//a[normalize-space()='SwitchTo']")));
            act.moveToElement(switchTo).perform();
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@href='Alerts.html' and normalize-space()='Alerts']"))).click();
            pause(2000);
    
            // ===== Alert with OK =====
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#OKTab']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#OKTab button.btn-danger"))).click();
            Alert okAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("OK Alert: " + okAlert.getText());
            okAlert.accept();
            pause(2000);

            // ===== Alert with OK & Cancel (choose Cancel) =====
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#CancelTab']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#CancelTab button.btn-primary"))).click();
            Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm Alert: " + confirm.getText());
            confirm.dismiss(); // Cancel
            String confirmMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo"))).getText();
            System.out.println("Confirm Result: " + confirmMsg);
            pause(2000);
    
            // ===== Alert with Textbox (Prompt) =====
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#Textbox']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#Textbox button.btn-info"))).click();
            Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
            prompt.sendKeys("Shoeb");
            prompt.accept();
            String promptMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))).getText();
            System.out.println("Prompt Result: " + promptMsg);
            pause(2000);
    
            System.out.println("== Demo complete on: " + browser + " ==");
        } finally {
            if (driver != null) driver.quit();
        }
    }
    
    // ---- Minimal multi-browser driver factory (no WebDriverManager) ----
    private static WebDriver createDriver(String browser) {
        switch (browser) {
            case "firefox":
                // If using old Selenium, add: System.setProperty("webdriver.gecko.driver", "path-to\\geckodriver.exe");
                return new FirefoxDriver();
            case "edge":
                // If using old Selenium, add: System.setProperty("webdriver.edge.driver", "path-to\\msedgedriver.exe");
                return new EdgeDriver();
            case "chrome":
            default:
                // If using old Selenium, add: System.setProperty("webdriver.chrome.driver", "path-to\\chromedriver.exe");
                return new ChromeDriver();
        }
    }
    
    // 2-second demo pause helper
    private static void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
    
    /*
     # Chrome (default, but shown for clarity)
		mvn -q org.codehaus.mojo:exec-maven-plugin:3.1.0:java \
  		-Dexec.mainClass=alertHandling.AlertTesting \
  		-Dbrowser=chrome

	 # Firefox
		mvn -q org.codehaus.mojo:exec-maven-plugin:3.1.0:java \
  		-Dexec.mainClass=alertHandling.AlertTesting \
  		-Dbrowser=firefox

	 # Edge
		mvn -q org.codehaus.mojo:exec-maven-plugin:3.1.0:java \
  		-Dexec.mainClass=alertHandling.AlertTesting \
  		-Dbrowser=edge
     */
    
    
}