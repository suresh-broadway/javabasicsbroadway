package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class HandlingDropDowns {
    WebDriver driver = new ChromeDriver();

   public void setUp(){
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   }
    public void simpleDropdown(){
       setUp();
       driver.get("https://testautomationpractice.blogspot.com/");

        WebElement countryText = driver.findElement(By.xpath("//label[text()='Country:']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",countryText);

        WebElement countryDropdown = driver.findElement(By.id("country"));
        Select sc = new Select(countryDropdown);
//        sc.selectByVisibleText("France");
//        sc.selectByIndex(5);
        sc.selectByValue("uk");
    }
    public void dynamicDropdown(){
       setUp();
       driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

       WebElement userNameField = driver.findElement(By.xpath("//input[@name='username']"));
       WebElement passwordField = driver.findElement(By.xpath("//input[@name='password']"));
       WebElement loginButton = driver.findElement(By.xpath("//button[text()=' Login ']"));

       userNameField.sendKeys("Admin");
       passwordField.sendKeys("admin123");
       loginButton.click();

       WebElement sideBarElement = driver.findElement(By.xpath("//span[text()='PIM']"));
       sideBarElement.click();

       WebElement jobTitleDropDown = driver.findElement(By.xpath("//label[text()='Job Title']/parent::div/following-sibling::div"));
       jobTitleDropDown.click();

       WebElement automationTesterOption = driver.findElement(By.xpath("//span[text()='Automaton Tester']"));
       automationTesterOption.click();
    }

    public static void main(String[] args) {
        HandlingDropDowns hdd = new HandlingDropDowns();
//        hdd.simpleDropdown();
        hdd.dynamicDropdown();
    }
}
