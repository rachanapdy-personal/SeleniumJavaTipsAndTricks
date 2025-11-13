package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropDown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement dropCountryElement = driver.findElement(By.xpath("//select[@id='country']"));
        Select dropCountry = new Select(dropCountryElement);

        /* select option from the dropdown

       Methods of Select ->
       1) SelectByVisibleText
       2) SelectByValue
       3) SelectByIndex

         */

        //dropCountry.selectByVisibleText("United States");
        //dropCountry.selectByValue("australia");
        //dropCountry.selectByIndex(5);
        // getOptions -> return all the options from the dropdown as a WebElement

        List<WebElement> options = dropCountry.getOptions();
        System.out.println("Number of options from the dropdown : " + options.size());
        Thread.sleep(2000);

        // printing the options
        for(WebElement option : options)
        {
            System.out.println(option.getText());
        }

        driver.quit();
        driver.close();

    }
}
