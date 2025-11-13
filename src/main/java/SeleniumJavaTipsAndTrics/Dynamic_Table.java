package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Dynamic_Table {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practice.expandtesting.com/dynamic-table");
        driver.manage().window().maximize();

        List<WebElement> rows =  driver.findElements(By.xpath("//table[@class='table table-striped']//tbody//tr"));
        System.out.println("Number of rows : " + rows.size());

        for(int r = 1; r<= rows.size() ; r++)
        {
           WebElement name = driver.findElement(By.xpath("//table[@class='table table-striped']//tbody//tr["+r+"]//td[1]"));
           if(name.getText().equals("Chrome")) {
              String cpuLoad = driver.findElement(By.xpath("//td[normalize-space()='Chrome']//following-sibling::*[contains(text(),'%')]")).getText();
              String value = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();

              if(value.contains(cpuLoad))
              {
                  System.out.println("CPU Load of Chrome is equal. " + value);
              }
              else
              {
                  System.out.println("CPU Load of Chrome is not equal. " + value);
              }
              break;
           }

        }
    }
}
