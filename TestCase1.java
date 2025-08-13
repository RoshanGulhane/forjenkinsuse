package testing_syncro;

import org.testng.annotations.Test;

import source_amazonlogin_Maven.AmazonProductPage1;
import source_amazonlogin_Maven.AmazonSearchPage;
import source_amazonlogin_Maven.Amazon_Homepage;
import source_amazonlogin_Maven.Azm_Login_Page;

public class TestCase1 extends LaunchQuit
{
	@Test
	public void login_search_wishlist_cart()
	{
		Amazon_Homepage homepage= new Amazon_Homepage(driver);
		homepage.hoveroverAccountList(driver);
		homepage.sighnin_click();
		
		
		Azm_Login_Page loginpage = new Azm_Login_Page(driver);
		loginpage.un();
		loginpage.cb();
		loginpage.pwd();
		loginpage.sigin();
		homepage.searchproduct_click();
		
		
		AmazonSearchPage searchpage = new AmazonSearchPage(driver);
		searchpage.firsttoy(driver);
		
		AmazonProductPage1 wishlist =new AmazonProductPage1(driver);
		  wishlist.Addtowishlist_click();
		  wishlist.ToCreate_click();
		  wishlist.ViewWishList_click();
		  wishlist.ViewCart_click();
		  
		
	}
	
	
	
}
