package stepDefinitions;

import driver.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.StorePage;
import utils.ConfigLoader;

public class AddToCartStepDefinitions {
    private WebDriver driver;
    private  final String LoginUrl= ConfigLoader.getInstance().getBaseUrl()+ "/store";

    @Given("I'm on the Store page")
    public void i_on_the_store_page() {
        driver= DriverManager.getDriver();
        new StorePage(driver).load(LoginUrl);
    }

    @When("I add a {string} to the cart")
    public void i_add_a_to_the_cart(String productName) throws InterruptedException {
        By addToCartBtn=By.cssSelector("a[aria-lable='Add "+productName+"to cart']");
        driver.findElement(addToCartBtn).click();
        By viewCartLink=By.cssSelector("a[title='View cart']");
        Thread.sleep(2000);
        driver.findElement(viewCartLink).click();

    }

    @Then("I should see {int} {string} in the cart")
    public void i_should_see_in_the_cart(int amount, String productName) throws InterruptedException {

    }
}
