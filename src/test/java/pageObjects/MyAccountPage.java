package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//h2[text()='My Account']")  // My account page heading
	WebElement msgHeading;
	
     ////div[@class='list-group'//a[text()='Logout']     //a[@class='list-group-item'][normalize-space()='Logout']
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")  // added in step6 for data driven
	WebElement lnkLogout;
	
	public boolean isMyAccountPageExists()
	{
		try
		{
			return(msgHeading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void clickLogout()
	{
		lnkLogout.click();
	}
}
