package utils;
import org.openqa.selenium.WebDriver;

import base.BasePage;
import pages.AccountSuccessPage;
import pages.HomePage;
import pages.RegisterPage;

public class PageObjectManager {
	private WebDriver driver;
	private HomePage homepage;
	private RegisterPage registerpage;
	private AccountSuccessPage accountsuccesspage;

	
	public PageObjectManager(WebDriver driver) 
	{
		this.driver = driver;
	}

	public HomePage getHomePage()
	{
		if(homepage==null)
		{
		homepage = new HomePage(driver);
		}
		return homepage;
	}
	
	public RegisterPage getRegisterPage()
	{
		if(registerpage==null)
		{
		registerpage = new RegisterPage(driver);
		}
		return registerpage;
	}
	public AccountSuccessPage getAccountSuccessPage()
	{
		if(accountsuccesspage==null)
		{
			accountsuccesspage =new AccountSuccessPage(driver);
		}
		return accountsuccesspage;
	}

}
