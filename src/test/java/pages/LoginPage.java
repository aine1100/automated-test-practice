package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String LOGIN_URL="https://askomdch.com/account/";
    private final By loginForm=By.cssSelector("form.woocommerce-form-login");
    private final By usernameField=By.id("username");
    private final By passwordField=By.id("password");
    private  final By loginButton=By.cssSelector("button[name='login']");
    private final By errorMessage=By.cssSelector(".woocommerce-error");
    private final By successMessage=By.cssSelector(".woocommerce-MyAccount-content");

    public LoginPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void openLoginPage(){
        driver.get(LOGIN_URL);
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginForm)
        );
    }

    public void enterUsernameOrEmail(String usernameorEmail){
        WebElement form=wait.until(ExpectedConditions.visibilityOfElementLocated(loginForm));
        WebElement username=form.findElement(usernameField);
        username.clear();
        if (usernameorEmail != null && !usernameorEmail.isEmpty()) {
            username.sendKeys(usernameorEmail);
        }
    }

    public void enterPassword(String password){
        WebElement form=driver.findElement(loginForm);
        WebElement passwordInput=form.findElement(passwordField);
        passwordInput.clear();
        if (password != null && !password.isEmpty()) {
            passwordInput.sendKeys(password);
        }
    }

    public void clickLoginButton(){
        WebElement form=driver.findElement(loginForm);
        form.findElement(loginButton).click();
    }

    public boolean isLoginFormDisplayed(){
        return driver.findElement(loginForm).isDisplayed();
    }
    public String getErrorMessage(){
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText().trim();
    }

    public String getSuccessMessage(){
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).getText().trim();
    }

    public boolean isDashboardDisplayed(){
        try {
            return wait.until(ExpectedConditions.urlContains("/account"))
                    && wait.until(ExpectedConditions.invisibilityOfElementLocated(loginForm));
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isLoginPageDisplayed() {

        return driver.getCurrentUrl().contains("/account/")
                && isLoginFormDisplayed();
    }

}
