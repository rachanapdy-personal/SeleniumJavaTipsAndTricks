package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IFrames {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();

        // Method 1
//        WebElement frameElement = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
//        driver.switchTo().frame(frameElement);
//        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("rachana");

        // method 2
        WebDriverWait myWait = new WebDriverWait(driver,Duration.ofSeconds(10));
        myWait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//frame[@src='frame_1.html']")));
        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("rachana");
    }
}
