
package stepDefinitions;

import pages.LoginPage;
import driver.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

import java.util.Map;

public class LoginStepDefinitions {

    private LoginPage loginPage;


    private LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(DriverManager.getDriver());
        }
        return loginPage;
    }


    @Given("the customer is on the Login page")
    public void customerIsOnLoginPage() {

        getLoginPage().openLoginPage();

        Assert.assertTrue(
                "Login page was not displayed",
                getLoginPage().isLoginFormDisplayed()
        );
    }

    @Given("the customer has an existing account")
    public void customerHasAnExistingAccount() {

        System.out.println("Using existing customer account");
    }


    @When("the customer enters the following login details:")
    public void customerEntersLoginDetails(DataTable dataTable) {

        Map<String, String> loginDetails = dataTable.asMap(String.class, String.class);

        getLoginPage().enterUsernameOrEmail(
                loginDetails.get("Username or Email")
        );

        getLoginPage().enterPassword(
                loginDetails.get("Password")
        );
    }


    @When("the customer clicks the {string} button")
    public void customerClicksButton(String buttonName) {

        Assert.assertEquals("LOG IN", buttonName);

        getLoginPage().clickLoginButton();
    }


    @Then("the system redirects the customer to their account dashboard")
    public void systemRedirectsCustomerToDashboard() {

        Assert.assertTrue(
                "Customer was not redirected to dashboard",
                getLoginPage().isDashboardDisplayed()
        );
    }

    @Then("the system displays the message {string}")
    public void systemDisplaysSuccessMessage(String expectedMessage) {

        String actualMessage = getLoginPage().getSuccessMessage();

        Assert.assertTrue(
                "Expected: " + expectedMessage +
                        " but received: " + actualMessage,
                actualMessage.contains(expectedMessage)
        );
    }


    @Then("the system displays the error message {string}")
    public void systemDisplaysErrorMessage(String expectedMessage) {

        String actualMessage = getLoginPage().getErrorMessage();

        Assert.assertTrue(
                "Expected error: " + expectedMessage +
                        " but received: " + actualMessage,
                actualMessage.contains(expectedMessage)
        );
    }

    @Then("the system does not authenticate the customer")
    public void systemDoesNotAuthenticateCustomer() {

        Assert.assertTrue(
                "Customer was unexpectedly authenticated",
                getLoginPage().isLoginFormDisplayed()
        );
    }

    @Then("the system keeps the customer on the {string} page")
    public void systemKeepsCustomerOnLoginPage(String pageName) {

        Assert.assertEquals("Login", pageName);

        Assert.assertTrue(
                "Customer was not kept on Login page",
                getLoginPage().isLoginPageDisplayed()
        );
    }
}
