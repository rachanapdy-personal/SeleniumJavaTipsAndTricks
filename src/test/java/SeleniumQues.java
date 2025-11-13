import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumQues {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
        driver.manage().window().maximize();
        WebElement element = driver.findElement(By.xpath("//div[@rel-title='Open New Tab']//a[text()='Click Here']"));
        element.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

//        WebElement element1 = driver.findElement(By.id("iFrame"));
//        driver.switchTo().frame(element1);

//          WebElement iFrameClick =  driver.findElement(By.xpath("//div[@class='newtabs horizontal']//ul//li[@id='iFrame']"));
//          iFrameClick.click();
           // driver.findElement(By.id("iFrame")).click();
        //
        //driver.navigate().to("https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame");

        //driver.findElement(By.xpath("//div[@class='newtabs horizontal']//ul/li[@class='resp-tab-item resp-tab-active']")).click();
        //wait.until(ExpectedConditions.visibilityOfAllElements((WebElement) By.xpath("//div[@class='newtabs horizontal']//ul/li[@class='resp-tab-item resp-tab-active']")));

       // chatgpt ----> driver.findElement(By.xpath("//div[@class='newtabs horizontal']//li[contains(text(),'iFrame')]")).click();
        driver.findElement(By.xpath("//div[@class='newtabs horizontal']//li[contains(text(),'iFrame')]")).click();
    }
}
