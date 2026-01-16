package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAutomation {
    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();

//        driver.get("https://www.saucedemo.com/");
//        WebElement un = driver.findElement(By.id("user-name"));
//        un.sendKeys("standard_user");
//        WebElement password = driver.findElement(By.id("password"));
//        password.sendKeys("secret_sauce");
//        WebElement loginButton = driver.findElement(By.id("login-button"));
//        loginButton.click();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

//        WebElement userNameField = driver.findElement(By.name("user-name"));
//        WebElement passwordField = driver.findElement(By.name("password"));
//        WebElement loginButton = driver.findElement(By.name("login-button"));
        WebElement userNameField = driver.findElement(By.className("input_error"));
        WebElement passwordField = driver.findElement(By.name("password"));
        WebElement loginButton = driver.findElement(By.className("submit-button"));

        userNameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();
    }
}
