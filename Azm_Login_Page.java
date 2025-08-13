package source_amazonlogin_Maven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Azm_Login_Page 
{

	WebDriver driver;
	//step1
	@FindBy(name="email")
	
	WebElement username;
	
	@FindBy(id="continue")
	
	WebElement continue_button;
	
	@FindBy(id="ap_password")
	
	WebElement password;
	
	@FindBy(id="signInSubmit")
	
	WebElement submit;

	
	//step2
	public void un()
	{
		username.sendKeys("8329640669");
	}
	public void cb()
	{
		continue_button.click();;
	}
	
	public void pwd()
	{
		password.sendKeys("Roshan@1991");
	}
	public void sigin()
	{
		submit.click();
	}
		//step3
		public Azm_Login_Page(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
	
	
	
	
}
