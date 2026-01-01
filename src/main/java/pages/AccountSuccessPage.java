package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import utils.Constants;

public class AccountSuccessPage {

	protected final WebDriver driver;

	public AccountSuccessPage(WebDriver driver) {
		this.driver = driver;
	}

	private By logoutButton = By.linkText("Logout");
	private By continueButton = By.linkText("Continue");
	private By successMsg = By.xpath("//div[@id='content']/p");

	public String getPageTitle() {
		return driver.getTitle();
	}
	public String getSuccessMsg(int index)
	{
		return driver.findElements(successMsg).get(index).getText();
	}
	
	public boolean isLogoutDisplay()
	{
		return driver.findElement(logoutButton).isDisplayed();
	}
	public void goToAccountPage()
	{
		driver.findElement(continueButton).click();
	}
	public void verifyAccountCreationSuccess(SoftAssert softAssert)
	{
		softAssert.assertEquals(getPageTitle(),Constants.successPageTitle, "Account Success page title mismatch");
		softAssert.assertEquals(getSuccessMsg(0),Constants.expectedSuccessMsgOne);
		softAssert.assertEquals(getSuccessMsg(1),Constants.expectedSuccessMsgTwo);
		softAssert.assertEquals(getSuccessMsg(2),Constants.expectedSuccessMsgThree);
		softAssert.assertEquals(getSuccessMsg(3),Constants.expectedSuccessMsgFour);
		softAssert.assertTrue(isLogoutDisplay(),"Logout button is NOT displayed on Account Success page");
	}
}
