package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class UploadFileWithoutUsingSendKeys {
    public static void main(String[] args) throws InterruptedException, AWTException {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("start-maximized"); // opens chrome in maximize mode
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.foundit.in/upload");
        driver.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
        Thread.sleep(3000);

        // 1st method using send keys
        //driver.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("/Users/rachanapandey/Downloads/Resume.pdf");

        // 2nd Using Robot Class
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",driver.findElement(By.xpath("//input[@id='file-upload']")));

        // 1) Copy the file path into clip board (Ctrl + C)
        StringSelection filePathSelection = new StringSelection("/Users/rachanapandey/Downloads/Resume.pdf"); // store file path
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePathSelection,null);
        Thread.sleep(3000);

        // 2) Ctrl + V
        Robot rb = new Robot();
        Thread.sleep(2000);
        rb.keyPress(KeyEvent.VK_META); // For mac
        rb.keyPress(KeyEvent.VK_V);
        rb.keyRelease(KeyEvent.VK_V);
        rb.keyRelease(KeyEvent.VK_META);
        Thread.sleep(3000);

        //3 Click on return/enter
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(3000);

    }
}
