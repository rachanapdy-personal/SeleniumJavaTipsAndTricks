package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.util.List;

public class FindNumberOfBooksOnScrollingPage {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("start-maximized"); // opens chrome in maximize mode
        WebDriver driver = new ChromeDriver(chromeOptions);
        JavascriptExecutor js = (JavascriptExecutor)driver;
        Actions act = new Actions(driver);

        driver.get("https://www.booksbykilo.in/new-books");

        //----------- by this approach only 20 books are capturing ------- need to find other options

        //List<WebElement> books = driver.findElements(By.xpath("//div[@id='productsDiv']//h3"));
        //System.out.println("Number pf books : " + books.size());


        //------------Using java script executor------------------
        /*
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,document.body.scrollHeight");
        List<WebElement> books = driver.findElements(By.xpath("//div[@id='productsDiv']//h3"));
        System.out.println("Number pf books : " + books.size());

         */

        // Correct Logic
        int previousCount = 0;
        int currentCount = 0;

        while (true)
        {
            List<WebElement> books = driver.findElements(By.xpath("//div[@id='productsDiv']//h3"));
            currentCount = books.size();

            if(previousCount == currentCount)
            {
                break;
            }
            previousCount = currentCount;

            // we can use other method --- like Action class --------
           // js.executeScript("window.scrollBy(0,document.body.scrollHeight)");  //js
            act.sendKeys(Keys.END).perform();
            Thread.sleep(5000);
        }
        System.out.println("Total number of books : " + previousCount);
        driver.quit();
    }
}
