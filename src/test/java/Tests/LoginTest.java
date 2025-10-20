package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
@Test
//extending from basetest class
public class LoginTest extends BaseTest  {
	public void testValidLogin() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername("admin@yourstore.com");
		loginpage.enterPassword("admin");
		loginpage.clickLogin();
		System.out.println("title of the page :"+driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Just a moment...");
	}
	

}
