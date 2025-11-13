package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class BootstrapDropdown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://codepen.io/wordqrei-the-styleful/pen/xbZMRrz");
        driver.manage().window().maximize();
        driver.switchTo().frame("result");

        // ----------> https://codepen.io/wordqrei-the-styleful/pen/xbZMRrz ---------

        // open dropdown options
        driver.findElement(By.xpath("//button[contains(@class,'multiselect dropdown-toggle btn btn-default')]")).click();

        // 1) select single option
        driver.findElement(By.xpath("//input[@value = 'HTML']")).click();

        // 2) capture all the elements and find out size
        List<WebElement> allOptions = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//li//label"));
        System.out.println("number of options : " + allOptions.size());

        // 3) printing all the options
//        for(WebElement option : allOptions)
//        {
//            System.out.println(option.getText());
//        }

        // Select multiple options
        for(WebElement option : allOptions)
        {
            if(option.getText().equals("CSS") || option.getText().equals("Angular"))
            {
                option.click();
            }
        }
    }

}
