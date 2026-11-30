package driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    public static WebDriver webDriver;
    public static void setDriver(WebDriver driver) {
        webDriver=driver;
    }

    public static WebDriver getDriver(){
        return webDriver;
    }

    public static void quitDriver(){
        if(webDriver !=null){
            webDriver.quit();
            webDriver=null;

        }
    }
}
