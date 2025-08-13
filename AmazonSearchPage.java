package source_amazonlogin_Maven;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonSearchPage 
{
	WebDriver driver;
	@FindBy(xpath="(//a[@class='a-link-normal s-line-clamp-3 s-link-style a-text-normal'])[1]")
	WebElement firsttoy;
	
	public void firsttoy(WebDriver driver)
	{
		firsttoy.click();
		Set<String> pcid= driver.getWindowHandles();
		System.out.println(pcid);
		Iterator<String> it1 =pcid.iterator();
		String parentid= it1.next();
		String childid= it1.next();
		System.out.println(parentid);
		System.out.println(childid);
		driver.switchTo().window(childid);  //control given to child ID from parentID
	}
	
	public AmazonSearchPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
