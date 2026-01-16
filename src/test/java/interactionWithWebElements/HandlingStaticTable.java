package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingStaticTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement staticText = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()",staticText);

        //find the total number of columns
        List<WebElement> totalNumberOfColumns = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th"));
        System.out.println("The total number of columns is "+totalNumberOfColumns.size());

        //find the total number of rows
        List<WebElement> totalNumberOfRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println("The total number of rows is "+totalNumberOfRows.size());

//        String tableText = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[1]")).getText();
//        System.out.println(tableText);

        for(int rows=2; rows<=totalNumberOfRows.size(); rows++){
            for(int columns=1; columns<=totalNumberOfColumns.size();columns++){
                String textOfTheColumn = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+rows+"]/td["+columns+"]")).getText();
                System.out.println(textOfTheColumn);
            }
        }

    }
}
