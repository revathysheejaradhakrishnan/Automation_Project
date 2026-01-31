package policybazar_TestPackage;
import org.testng.Assert;
import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;

public class MemberSelPage_TestClass extends BaseClass {
	
	@Test(priority=0)
	public void genderSelectionTest()
	{
		homeObj.gender("female");
	}
	 @Test(priority=1)
	 public void membersTest()
	 {
		 homeObj.moreMembers();
	 }

	 @Test(priority=2)
	 public void memberSelectionTest()
	 {
	       
	    homeObj.selectMember();
	        
	 }
	 
	 
	  @Test(priority=3)
	  public void validateHomePageMainLinkTest() throws Exception
	    {
	        
	        int responseCode = homeObj.validateHomePageMainLink();
	        System.out.println("Home Page URL Response Code: " + responseCode);
	        Assert.assertNotEquals(responseCode, 0,"Home Page URL request failed or timed out.");
	        Assert.assertTrue(responseCode < 400,"Home Page main URL is broken. Response code: " + responseCode);
	    }
	  
	  @Test(priority=4)
	  public void validateAllLinksOnHomePageTest() throws Exception
	  {
	      boolean brokenFound = homeObj.validateAllLinksOnPage();
	      Assert.assertFalse(brokenFound, "One or more broken links found on the page");
	  }
	  
	  
	
	 
	 @Test(priority=5)
	 public void languageverifyTest()
		{
		    String default_language = homeObj.language();
		    System.out.println("Default language displayed on Home Page: " + default_language);
            Assert.assertEquals( default_language, "English","Default language is English");
            System.out.println("Language verification PASSED");

		}
	 
	 
	 @Test(priority=6)
	 public void titleverificationTest()
		{
		    String pageTitle = homeObj.title();
		    System.out.println("Home Page Title: " + pageTitle);
            Assert.assertTrue(pageTitle.contains("PolicyBazaar"),"Title does not contain 'PolicyBazaar'");
            System.out.println("Title verification PASSED");
		}
	 
	 
	 @Test(priority=7,enabled=false)
	 public void totalLanguagesTest()
	 {
		 homeObj.countOfLanguages();
	 }
	 
	 @Test(priority=8)
	 public void logoTest()
	 {
		//Assert.assertTrue(homeObj.logodisplay(), "Logo is displayed");
		 boolean isDisplayed = homeObj.logodisplay();
		 System.out.println("Logo displayed status: " + isDisplayed);
         Assert.assertTrue(isDisplayed, "Logo is not displayed");
	 }
	 
	 @Test(enabled=false)
	 public void languageSelectionTest()
	 {
		 homeObj.selectLanguage("malayalam");
	 }
	 
	 
	 
	 @Test(priority=9)
	 public void verifyPlanTypesTest() 
	 {
	        homeObj.plantypes();
	        System.out.println("Plan type selection test executed successfully");
	 }
	 
	 @Test(priority=10)
	 public void scrollDownTest()
	 {
		 homeObj.scrollDown();
	 }
	 
	 
	 @Test(priority=11,dependsOnMethods="scrollDownTest")
	 public void screenshotTest() throws Exception
	 {
		 homeObj.screensht();
	 }
	 
	 @Test(priority=12)
	 public void insurerTypeTest()
	 {
		 homeObj.insurertypeChange();
		 System.out.println("Insurer type selection test executed successfully and changed from private to public");
	 }
	 
	 
	 
	 @Test(priority=13)
	 public void continuebtnTest()
	 {
		 homeObj.continueclick(); 
     }
	 
}


