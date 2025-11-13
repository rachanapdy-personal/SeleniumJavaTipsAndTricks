package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class FileUpload {
    public static void main(String[] args) throws InterruptedException, AWTException {
        WebDriver wd = new ChromeDriver();
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wd.get("https://www.foundit.in/upload");
        wd.manage().window().maximize();

        wd.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
        Thread.sleep(3000);

        // Upload Any file via send keys method - using send keys method
        //wd.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("/Users/rachanapandey/Downloads/Resume.pdf");

        // using Robot class
        //wd.findElement(By.xpath("//input[@id='file-upload']")).click();

        JavascriptExecutor js = (JavascriptExecutor)wd;
        js.executeScript("arguments[0].click();",wd.findElement(By.xpath("//input[@id='file-upload']")));

        // 1) copy the file path into clipboard(Ctrl + C)

        StringSelection filePathSelection = new StringSelection("/Users/rachanapandey/Downloads/Resume.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePathSelection,null);

        Thread.sleep(3000);

        // 2) Ctrl + V

        Robot rb = new Robot();
        rb.keyPress(KeyEvent.VK_META);
        rb.keyPress(KeyEvent.VK_V);
        rb.keyRelease(KeyEvent.VK_META);
        rb.keyRelease(KeyEvent.VK_V);

        Thread.sleep(3000);


        // 3) Click on return/enter key
//
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);
    }

}
