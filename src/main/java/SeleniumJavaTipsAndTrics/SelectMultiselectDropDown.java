package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectMultiselectDropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        WebElement colours = driver.findElement(By.id("colors"));
        //System.out.println(colours.getText());

        Select select = new Select(colours);
        if(select.isMultiple())
        {
            select.selectByVisibleText("Yellow");
            select.selectByVisibleText("Blue");
            //select.selectByVisibleText("Green");
        }
        List<WebElement> options = select.getAllSelectedOptions();
        for(WebElement option : options)
        {
            System.out.println(option.getText());
        }
    }
}
