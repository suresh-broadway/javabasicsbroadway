package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CSSSelectorExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
        //finding the elements
//        WebElement userNameField = driver.findElement(By.cssSelector("input#user-name"));
//        WebElement passwordField = driver.findElement(By.cssSelector("input#password"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input#login-button"));
//        WebElement userNameField = driver.findElement(By.cssSelector("input.input_error.form_input"));
//        WebElement passwordField = driver.findElement(By.id("password"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input.submit-button.btn_action"));
//        WebElement userNameField = driver.findElement(By.cssSelector("input[data-test='username']"));
//        WebElement passwordField = driver.findElement(By.cssSelector("input[placeholder='Password']"));
//        WebElement loginButton = driver.findElement(By.cssSelector("input[id='login-button']"));
        WebElement userNameField = driver.findElement(By.cssSelector("input.input_error[placeholder='Username']"));
        WebElement passwordField = driver.findElement(By.cssSelector("input.input_error.form_input[placeholder='Password']"));
        WebElement loginButton = driver.findElement(By.cssSelector("input.submit-button[data-test='login-button']"));

        //interacting with the elements
        userNameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

    }
}
