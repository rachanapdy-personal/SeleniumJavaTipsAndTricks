package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class AutomationPracticeSearchCountTitleOfWebPages {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // xpath of the search box
        WebElement searchBox = driver.findElement(By.xpath("//input[@class='wikipedia-search-input']"));
        searchBox.sendKeys("Selenium");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        // wait a bit for a result to load
        Thread.sleep(2000);

        // counts the number of links
        List<WebElement> allSearchLinks = driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']/a"));
        System.out.println("Number of search result links: " + allSearchLinks.size());

        //click on each links using for a loop
        for(WebElement link : allSearchLinks)
        {
            link.click();
            Thread.sleep(2000); // wait for a moment to open new tab
        }

        // Get IDs for every browser handle
        Set<String> allWindowIds = driver.getWindowHandles();
        System.out.println(allWindowIds.size());

        //Print Each window ID
        for(String window : allWindowIds)
        {
            System.out.println("Window ID: " + window);
        }

        // Close a specific browser window (for example, close the tab that is not the parent)

        String parentWindowId = driver.getWindowHandle();
        for(String window : allWindowIds)
        {
            if(!window.equals(parentWindowId))
            {
                driver.switchTo().window(window);
                System.out.println("Closing window : " + driver.getTitle());
                driver.close();
            }
        }

        // Switch back to parent and close it last
        Thread.sleep(2000);
        driver.switchTo().window(parentWindowId);
        System.out.println("Closing parent window (Last window) : " + driver.getTitle());
        driver.close();
    }
}
