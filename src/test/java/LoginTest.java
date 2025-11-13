import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {
        // Path to your Excel file
        String filePath = "src/test/resources/TestData.xlsx";

        // Read data
        String username = ExcelUtils.getCellData(filePath, "Sheet1", 1, 0);
        String password = ExcelUtils.getCellData(filePath, "Sheet1", 1, 1);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // Send data to UI
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();

        driver.quit();
    }
}
