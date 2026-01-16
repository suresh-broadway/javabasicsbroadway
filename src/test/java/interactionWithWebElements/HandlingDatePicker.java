package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingDatePicker {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/datepicker/");

        WebElement iFrameElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(iFrameElement);

        WebElement datePicker = driver.findElement(By.id("datepicker"));
//        datePicker.sendKeys("03/25/2027");
        datePicker.click();

        String year = "2028";
        String month = "December";
        String day = "31";

        while(true){
            WebElement monthField = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
            WebElement yearField = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']"));
            WebElement nextButton = driver.findElement(By.xpath("//span[text()='Next']"));

            String monthText = monthField.getText();
            String yearText = yearField.getText();

            if(monthText.equals(month) && yearText.equals(year)){
                break;
            }else{
                nextButton.click();
            }
        }

        List<WebElement> calendarDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));

        for(WebElement date : calendarDates){
            if(date.getText().equals(day)){
                date.click();
            }
        }
    }
}
