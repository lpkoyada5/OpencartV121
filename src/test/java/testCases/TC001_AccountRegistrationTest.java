package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	/*
	 * commented because they moved to BaseClass because they need in every test case and to avoid duplication
	 * 
	 * 
	public WebDriver driver; 

	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://demo.opencart.com/");
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
	}
	
	@AfterClass
	void tearDown()
	{
		driver.quit();
	}*/
	
	@Test(groups={"regression","Master"})
  public	 void verify_account_registration()
	{
		//logger.info("*** Starting TC001_Registration ****"); 
		
		logger.info("*** Starting TC001_Registration ****");
	try
	{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("*** Clicked on MyAccount ****");
		hp.clickRegister();
		logger.info("*** Clicked on Register ****");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("*** Providing Cust details ****");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());
		
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("*** Validating Expected Message ****");
		
		String confmsg=regpage.getConfirmationMsg();
		
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
	  catch(Exception e)
	  {
		  logger.error("Test failed");
		 // logger.debug("Debug logs");
		  Assert.fail();
	  }
	
	logger.info("**** Test finished for TC001 ");
	
	
	
	
	
	/*
	 * commented because they moved to BaseClass because they need in every test case and to avoid duplication
	public String randomString()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
		
	}
	
	public String randomNuumber()
	{
		String generatednumber=RandomStringUtils.randomNumeric(10);
		return generatednumber;
		
	}
	
	public String randomAlphaNumeric()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(3);
		String generatednumber=RandomStringUtils.randomNumeric(3);
		return generatedstring+"@"+generatednumber;
		
	}*/
	
	
}
}
