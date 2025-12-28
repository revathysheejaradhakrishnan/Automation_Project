package policybazar_PagePackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CityPageClass {
	
	ChromeDriver driver;
	
	@FindBy(xpath="//*[@id=\"city\"]")WebElement cityelement;
	@FindBy(xpath="//*[@id=\"step3ContinueBtn\"]")WebElement continueclick;
	
	public CityPageClass(ChromeDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	public void citySelection(String city)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(cityelement));
		cityelement.sendKeys(city);
		continueclick.click();
		
	}
	
	
	

}
