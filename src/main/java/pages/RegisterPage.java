package pages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	private WebDriver driver;
	private By firstNameField = By.id("input-firstname");
	private By lastNameField = By.id("input-lastname");
	private By emailField = By.id("input-email");
	private By telephoneField = By.id("input-telephone");
	private By passwordField = By.id("input-password");
	private By confirmPasswordField = By.id("input-confirm");
	private By privacyPolicyCheckbox = By.xpath("//input[@type='checkbox']");
	private By continueButton = By.xpath("//input[@value='Continue']");

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterFirstName(String firstName) {
		driver.findElement(firstNameField).sendKeys(firstName);
	}

	public void enterLastName(String lastName) {
		driver.findElement(lastNameField).sendKeys(lastName);
	}

	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}

	public void enterTelephone(String telephone) {
		driver.findElement(telephoneField).sendKeys(telephone);
	}

	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
		driver.findElement(confirmPasswordField).sendKeys(password);
	}

	public void acceptPrivacyPolicy() {
		driver.findElement(privacyPolicyCheckbox).click();
	}

	public void submitRegistration() {
		driver.findElement(continueButton).click();
	}
	
	public void fillMandatoryDetails(Map<String, String> data, String email)
	{
		enterFirstName(data.get("FirstName"));
		enterLastName(data.get("LastName"));
		enterEmail(email);
		enterTelephone(data.get("Telephone"));
		enterPassword(data.get("Password"));
	}
	
}
