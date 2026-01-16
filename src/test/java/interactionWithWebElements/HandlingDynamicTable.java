package interactionWithWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingDynamicTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice.expandtesting.com/dynamic-table");
        List<WebElement> totalNumberOfRows = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
        System.out.println(totalNumberOfRows.size());

        for(int rows=1; rows<=totalNumberOfRows.size();rows++){
            WebElement firstColumnCheck = driver.findElement(By.xpath("//table[@class='table table-striped']//tr["+rows+"]/td[1]"));

            if(firstColumnCheck.getText().equals("Chrome")){
                String cpuLoadInTable = driver.findElement(By.xpath("//td[text()='Chrome']/following-sibling::td[contains(text(),'%')]")).getText();
                String cpuLoadValueInYellowText = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
                if(cpuLoadValueInYellowText.contains(cpuLoadInTable)){
                    System.out.println("The value is same");
                }else{
                    System.out.println("The value is not same");
                }

            }
        }
    }
}
