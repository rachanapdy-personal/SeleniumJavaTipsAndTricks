import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class BingTest {
    @Test
    public void openBing() {
        //WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.bing.com");
        System.out.println("Title (BingTest): " + driver.getTitle());
        driver.quit();
    }
}
