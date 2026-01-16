package seleniumwaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait explicitWaitExample = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        WebElement userNameField = explicitWaitExample.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Username']")));
        userNameField.sendKeys("standard_user");

        WebElement passwordField = explicitWaitExample.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-test='password']")));
        passwordField.sendKeys("secret_sauce");

        WebElement loginButton = explicitWaitExample.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-test='login-button']")));
        loginButton.click();
    }
}
