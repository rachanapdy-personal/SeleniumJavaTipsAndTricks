package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleHiddenElementPart2 {
    public static void main(String[] args) {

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
        WebElement dropdown = driver.findElement(By.xpath("//label[text()='Employment Status']/following::div[contains(@class, 'oxd-select-wrapper')][1]"));
        dropdown.click();
        //select single option

//        WebElement element = driver.findElement(By.xpath("//span[text()='Full-Time Probation']"));
//        System.out.println(element.getText());
//        element.click();

        // count number of options
        List<WebElement> elements = dropdown.findElements(By.xpath(".//span"));
        for (WebElement element : elements)
        {
            System.out.println(element.getText());
        }
        System.out.println(elements.size());

    }
}
