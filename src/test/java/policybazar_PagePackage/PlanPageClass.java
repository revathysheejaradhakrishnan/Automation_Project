package policybazar_PagePackage;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PlanPageClass {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"2\"]")WebElement decidelater;
	@FindBy(xpath="//*[@id=\"viewPlansBtn\"]")WebElement viewPlans;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/div/section[1]/p/div/a")WebElement howitWorksLink;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/div/section[1]/p/modal/div/div/a")WebElement close;
	@FindBy(xpath="//*[@id=\"desclaimerText\"]")WebElement disclaimer;
	public PlanPageClass(WebDriver driver)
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
	
	public void homevisit() throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(decidelater)).click();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(viewPlans)).click();
		System.out.println("The following pages of policy bazar cannot be accessed by automation");
		
	}
	
	
	
	public void disclamermthd()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,2500)");
		disclaimer.click();
		
	}

}
