package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//button[@id='alertBtn']")).click(); //opens alert
        Thread.sleep(3000);

        //1
//        Alert alert = driver.switchTo().alert();
//        alert.accept();

        //2 Explicit wait
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//        alert.accept();

        //3 Javascript executor
        JavascriptExecutor js = (JavascriptExecutor)driver;
        try {
            js.executeScript("window.alert=function{};");
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        driver.quit();

    }
}
