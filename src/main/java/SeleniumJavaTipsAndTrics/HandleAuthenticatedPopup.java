package SeleniumJavaTipsAndTrics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthenticatedPopup {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        //driver.get("https://the-internet.herokuapp.com/basic_auth");

        //syntax for handle popup
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }
}
