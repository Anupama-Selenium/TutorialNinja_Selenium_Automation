package stepDefinations.ui;

import utils.TestUtils;
import java.util.Map;

import org.testng.Assert;

import utils.Constants;
import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

public class TC_RF_001_RegisterAccount extends BaseTest {
	@Given("User opens the application")
	public void user_opens_the_application() {
		getLogger().info("Application is opening");
	}

	@When("User navigates to register page from My Account")
	public void user_navigates_to_register_page_from_my_account() {
		var homePage = pageObjectManager.getHomePage();
		homePage.openMyAccountMenu();
		homePage.clickRegister();
		getLogger().info("Navigating to Register page");
	}

	@When("User enters mandatory details")
	public void user_enters_mandatory_details(DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String email = TestUtils.generateEmail();
		pageObjectManager.getRegisterPage().fillMandatoryDetails(data, email);
		getLogger().info("Entered mandatory registration details with dynamic email");
	}

	@When("User accepts privacy policy")
	public void user_accepts_privacy_policy() {
		pageObjectManager.getRegisterPage().acceptPrivacyPolicy();
	}

	@When("User submits the registration form")
	public void user_submits_the_registration_form() {
		pageObjectManager.getRegisterPage().submitRegistration();
		getLogger().info("User submitted registration form");
	}

	@Then("Account should be created successfully and navigated to account success page")
	public void account_should_be_creted_successfully_and_navigated_to_account_success_page() {
		var accountSuccessPage = pageObjectManager.getAccountSuccessPage();
		accountSuccessPage.verifyAccountCreationSuccess(getSoftAssert());
		getLogger().info("Validating account success page");
	}

	@When("User continues from Account Success page")
	public void user_continues_from_account_success_page() {
		pageObjectManager.getAccountSuccessPage().goToAccountPage();
		getLogger().info("User continues from Account Success page");
	}

	@Then("User should be navigated to Account page")
	public void user_should_be_navigated_to_account_page() {
		getSoftAssert().assertEquals(pageObjectManager.getHomePage().getTitle(), Constants.accountPageTitle,
				"Account page title mismatch");
	}
	
}
