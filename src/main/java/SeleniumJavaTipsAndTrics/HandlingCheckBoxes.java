package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingCheckBoxes {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        /*  // Select 1 checkbox
        WebElement element = driver.findElement(By.xpath("//input[@id='wednesday']"));
        element.click();
        System.out.println(element.getText();
         */

         /*  // Select all checkboxes
        List<WebElement> elements = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for(WebElement element : elements)
        {
            element.click();
            System.out.println(element.getText());
        }


        // Select last 3 checkboxes
        // total number of checkbox - how many checkboxes we want to select = starting index
        // 7-3 = 4
        List<WebElement> elements = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        int size = elements.size() - 3;
        for(int i = size ; i< elements.size() ; i++)
        {
            WebElement checkbox = elements.get(i);
            checkbox.click();
            System.out.println(checkbox.getAttribute("value"));
        }

          */

        // select first three checkboxes select
        List<WebElement> elements = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for(int i=0; i<3; i++)
        {
            WebElement checkbox = elements.get(i);
            checkbox.click();
            System.out.println(checkbox.getAttribute("value"));
        }

        // unselect checkboxes if they are selected
        Thread.sleep(5000);
        for(WebElement ele : elements)
        {
            if(ele.isSelected())
            {
                ele.click();
            }
        }
    }
}
