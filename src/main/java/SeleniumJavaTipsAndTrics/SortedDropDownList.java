package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortedDropDownList {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //Sorted list
        //Select dropDown = new Select(driver.findElement(By.xpath("//select[@id='animals']")));

        //Un Sorted list
        Select dropDown = new Select(driver.findElement(By.xpath("//select[@id='colors']")));
        ArrayList originalList = new ArrayList<>();
        ArrayList tempList = new ArrayList<>();

        List<WebElement> options = dropDown.getOptions();

        for(WebElement option : options)
        {
            originalList.add(option.getText());
            tempList.add(option.getText());
        }
        System.out.println("Before sorting.........");
        System.out.println("original list befor sorting : " + originalList);
        System.out.println("temorary list befor sorting : " + tempList);

        Collections.sort(tempList);

        System.out.println("After sorting.........");
        System.out.println("original list befor sorting : " + originalList);
        System.out.println("temorary list befor sorting : " + tempList);

        if(originalList.equals(tempList))
        {
            System.out.println("List box is sorted");
        }
        else
        {
            System.out.println("List box is not sorted");
        }
        driver.quit();
    }
}
