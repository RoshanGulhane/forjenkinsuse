package source_amazonlogin_Maven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonProductPage1 
{
		WebDriver driver;
		
		@FindBy(xpath="//input[@id='add-to-wishlist-button-submit']")
		WebElement wishlist;
		
		@FindBy(xpath="//input[@class='a-button-input a-declarative'])[3]")
		WebElement Create;
		
		@FindBy(xpath="(//a[@class='a-button-text'])[5]")
		WebElement ViewWishList;
		
		@FindBy(linkText="View Cart")
		WebElement ViewCart;
		
		public void Addtowishlist_click() 
		{
			wishlist.click();
		}
	
		public void ToCreate_click() 
		{
			Create.click();
		}
		
		public void ViewWishList_click() 
		{
			ViewWishList.click();
		}
		public void ViewCart_click() 
		{
			ViewCart.click();
		}
		
		public AmazonProductPage1(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		
		
		
		
}
