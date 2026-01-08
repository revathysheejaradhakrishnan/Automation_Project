package policybazar_TestPackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;


public class BazarPage_TestClass  extends BaseClass
{
	@Test(priority=0)
	public void bazarTest()
	{
		homeObj.bazarmthd();
	}
	
	@Test(priority=1)
	public void titleverificationTest()
	{
	    String pageTitle = bazarObj.pagetitle();
	    System.out.println("Current Page Title: " + pageTitle);
	    Assert.assertEquals(pageTitle,"Insurance - Compare & Buy Insurance Plans - Health, Term, Life, Car, Bike, Investment");

        System.out.println("Title verification PASSED");
	}
 
	@Test(priority=2)
	public void linkTest() throws Exception
	{
		int responseCode = bazarObj.linkvalidation("https://www.policybazaar.com/");

		if (responseCode >= 200 && responseCode < 400) {
		    System.out.println("link is valid with response code "  + responseCode);
		}
		else if (responseCode == 403) {
		    System.out.println(" Restricted link ");
		}
		else if (responseCode == 0) {
		    System.out.println(" No response received " );
		}
		else {
		    System.out.println("Broken link with response code "  + responseCode);
		}

	}
	
	@Test(priority=3,enabled=false)
	public void allLinksTest() throws Exception
	{
		bazarObj.validateAllLinksOnPage();
	}
	
	@Test(priority=3)
	public void moreAboutPolicyBazarTest() throws Exception
	{
		bazarObj.moreAboutPb();
		System.out.println("More details about policy bazar is viewed.");
	}
	
	@Test(priority=4)
	public void customerTest()
	{
		bazarObj.customerReview();
	}
	
	@Test(priority=5)
	public void insuranceTypesTest()
	{
		bazarObj.insurancetypesmthd();
	}
	
	@Test(priority=6)
	public void partnerTest()
	{
		bazarObj.partnermthd();
	}
	
	
}
