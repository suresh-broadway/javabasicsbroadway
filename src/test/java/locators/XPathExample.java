package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPathExample {
    public void goToAutomationPracticeSite(){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement startButton = driver.findElement(By.xpath("//button[text()='START']"));
        startButton.click();
    }
    public void goToSauceDemoSite(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        WebElement usernameField = driver.findElement(By.xpath("//input[@class='input_error form_input' and @placeholder='Username']"));
        WebElement passwordField = driver.findElement(By.xpath("//input[contains(@id,'password')]"));
        WebElement loginButton = driver.findElement(By.xpath("//input[starts-with(@name,'l')]"));

        usernameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();
    }

    public static void main(String[] args) {
        XPathExample obj1 = new XPathExample();
        obj1.goToAutomationPracticeSite();
        //obj1.goToSauceDemoSite();
    }
}
