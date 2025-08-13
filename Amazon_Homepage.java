package source_amazonlogin_Maven;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Amazon_Homepage 
{
	WebDriver driver;  //global variable
	
	//step1
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	
	WebElement accountAndList;
	
	@FindBy(xpath="(//span[.='Sign in'])[1]")
	
	WebElement signin;
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	
	WebElement searchproduct;
	
	
	//step2
	public void hoveroverAccountList(WebDriver driver)
	{
		Actions a1 = new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}	
	
	public void sighnin_click()
	{
		signin.click();
	}
	
	public void searchproduct_click()
	{
		searchproduct.sendKeys("Toys"+Keys.ENTER);
		
	}
		//step3
		public Amazon_Homepage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		
		{
	}
	
	
	
}
