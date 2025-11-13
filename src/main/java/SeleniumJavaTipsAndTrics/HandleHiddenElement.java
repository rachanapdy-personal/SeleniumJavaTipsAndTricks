package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleHiddenElement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");
        driver.manage().window().maximize();


       // ---> https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList -----

        // Login steps
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        // clicking on PIM
        driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click(); //PIM
        //clicked on dropdown
        driver.findElement(By.xpath("//label[text()='Job Title']/following::div[contains(@class, 'oxd-select-wrapper')][1]")).click();

        // select single option
        //driver.findElement(By.xpath("//span[normalize-space()='Automaton Tester']")).click();

        //count number of options
        List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));
        System.out.println("Number of options in job title : " + options.size());
        for(WebElement option : options)
        {
            System.out.println(option.getText());
        }


        Thread.sleep(3000);
    }
}
