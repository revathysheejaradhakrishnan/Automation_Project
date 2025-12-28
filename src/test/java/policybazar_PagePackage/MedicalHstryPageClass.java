package policybazar_PagePackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MedicalHstryPageClass {
	
	ChromeDriver driver;
	
	@FindBy(xpath="//*[@id='form4']//label")List<WebElement> diseases;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/div/section[2]/button")WebElement viewplans;
	@FindBy(xpath="//*[@id=\"form4\"]/div[3]/label")WebElement whatsapp;
	// //*[@id="form4"]/div[3]/label
	// //*[@id="form4"]/div[3]/label/span
	
	public MedicalHstryPageClass(ChromeDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	

		public void medicalConditions(String conditionNames) 
		{
			String[] conditions = conditionNames.split(",");

		    for (String condition : conditions) 
		    {
			for (WebElement disease : diseases) 
			{

		            if (disease.getText().equalsIgnoreCase(condition.trim()))
		            {
		            	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		       		    wait.until(ExpectedConditions.elementToBeClickable(disease)).click();
		                break;
		            }
		        }
		    }
		 }


	 public void whatsapptoggle()
	 {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.elementToBeClickable(whatsapp)).click();

	 }
	 
	 public void plan()
	 {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.elementToBeClickable(viewplans)).click();
		 
     }
	 
	 public void navigation()
	 {
		 new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOf(viewplans));
		 driver.get("https://health.policybazaar.com/home-visit?mocked=true");
		 new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("mocked=true"));
			// https://health.policybazaar.com/quotes?mocked=true
	 }

}
