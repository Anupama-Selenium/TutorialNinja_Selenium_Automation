package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class HomePage extends BasePage{
	private By myAccountMenu = By.xpath("//span[text()='My Account']");
	private By registerLink = By.linkText("Register");
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	 
	public void openMyAccountMenu()
	{
//		driver.findElement(myAccountMenu).click();
		click(myAccountMenu);
	}
	public void clickRegister()
	{
		
		click(registerLink);
	}
	public String getTitle()
	{
		return driver.getTitle();
	}

	
}
