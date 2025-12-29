package policybazar_PagePackage;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PlanPageClass {
	
	ChromeDriver driver;
	@FindBy(xpath="//*[@id=\"2\"]")WebElement decidelater;
	@FindBy(xpath="//*[@id=\"viewPlansBtn\"]")WebElement viewPlans;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/div/section[1]/p/div/a")WebElement howitWorksLink;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/div/section[1]/p/modal/div/div/a")WebElement close;
	@FindBy(xpath="//*[@id=\"desclaimerText\"]")WebElement disclaimer;
	public PlanPageClass(ChromeDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	public void homevisitWorks()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(howitWorksLink)).click();
		wait.until(ExpectedConditions.elementToBeClickable(close)).click();
		
	}
	
	public void homevisit()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(decidelater)).click();
		wait.until(ExpectedConditions.elementToBeClickable(viewPlans)).click();
		
	}
	
	public void navigation()
	{
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		
	   driver.get("https://health.policybazaar.com/quotes?encenq=QXVLbFh4NmlOU0thamczMGlPM2NIRDZOZmw1ZWY3VUZza3FXc0c0N1V5OD0&enquiryid=OTY2MTI0NDgx&gad_campaignid=346719062&gad_source=1&gbraid=0AAAAADwVZjJCv7HcbvqSBT7i0e_iFUlIS&gclid=EAIaIQobChMI7-365fHbkQMVfxSDAx3flBNVEAAYASAAEgLLcfD_BwE&k=eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJFbnF1aXJ5SWQiOjk2NjEyNDQ4MSwiRXhwaXJ5VGltZSI6MTc2ODUwMTk5MSwiUm9sZSI6bnVsbH0.YM_GQozGrzSbpeetms9rzVaK4hLMCza6OXqveorcNibEFoajjCzDCTMRMIUi6rWcS-KlVRFfruKqjPttsKydM2S4Y4vTkr4EJ4ArTCXnoyEOaZtnLZXtCwuKX76U9NtMZ4ul7NmZEFEoIM5wyeOpHLgV_thdjgF9kSwRkfQr7Hw&new=1&offerid=6&profileid=178491868&utm_campaign=PolicyBazaar_Health_Exact00Health_Insurance&utm_medium=cpc&utm_source=google_brand&utm_term=Policybazaar%20health%20insurance");
	   System.out.println("The following pages of policy bazar cannot be accessed by automation");
	   System.out.println("Navigating back to home Page");
	   driver.get("https://health.policybazaar.com/");
	}
	
	public void disclamermthd()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,2500)");
		disclaimer.click();
		
	}

}
