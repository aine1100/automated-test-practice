package hooks;

import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hookManager {
    DriverManager driverManager;

    @Before
    public void setup(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);
        System.out.println("Browser opened successfully");
    }

    @After
    public void tearDown(){
        driverManager.quitDriver();
        System.out.println("Browser closed successfully");
    }
}
