package page.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import page.methods.FormMethods;

import java.util.List;
import java.util.Map;

import static page.steps.Hooks.driver;

public class FormSteps{

    private WebDriver driver;

    public FormSteps() {
        driver = Hooks.driver;
    }

    @Given("I navigate to {string}")
    public void i_navigate_to(String url) {

        FormMethods.enterUrl(url, driver);
    }

    @When("I enter the following credentials:")
    public void i_enter_the_following_credentials(io.cucumber.datatable.DataTable dataTable) {

        // Convert DataTable to List of Maps
        List<Map<String, String>> credentialsList = dataTable.asMaps(String.class, String.class);

        // Iterate through each set of credentials and perform login
        for (Map<String, String> credentials : credentialsList) {
            System.out.println("Map keys: " + credentials.keySet());
            String username = credentialsList.get("username");
            String password = credentialsList.get("password");
            System.out.println("Username: " + username + ", Password: " + password);
            FormMethods.performLogin(driver, username, password);

    }
    }

    @Then("I should see the dashboard page")
    public void i_enter_the_following_credentials() {
        FormMethods.verifyDashboardPage(driver);
    }
}