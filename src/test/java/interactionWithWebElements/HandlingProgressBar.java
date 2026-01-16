package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingProgressBar {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://demoqa.com/progress-bar");

        WebElement startButton = driver.findElement(By.xpath("//button[text()='Start']"));
        startButton.click();

        By restButton = By.xpath("//button[text()='Reset']");

        WebElement finalOutcome = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(restButton));
        finalOutcome.click();
    }
}
