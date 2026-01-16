package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class CheckBoxExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

//        WebElement sundayCheckbox = driver.findElement(By.id("sunday"));
//        sundayCheckbox.click();

        List<WebElement> weekDaysCheckBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']/following-sibling::label"));

        for(WebElement weekDayCheckBox: weekDaysCheckBoxes){
            if(weekDayCheckBox.getText().equals("Sunday")){
                weekDayCheckBox.click();
            }
            else if(weekDayCheckBox.getText().equals("Tuesday")){
                weekDayCheckBox.click();
            }
        }




    }
}

