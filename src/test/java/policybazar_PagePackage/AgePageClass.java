package policybazar_PagePackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AgePageClass {
	
	ChromeDriver driver;
	
	@FindBy(xpath="//*[@id=\"Self\"]")WebElement myage; 
	@FindBy(xpath="//*[@id=\"Mother\"]")WebElement motherage;
	@FindBy(xpath="/html/body/div[1]/div/div[1]/form/section[1]/article/div[2]/div/div/label/select")WebElement fatherage;
	@FindBy(xpath="")WebElement sisterage;
	@FindBy(xpath="/html/body/div[1]/div/div[1]/form/section[2]/button")WebElement continuebtn;
	
	
	public AgePageClass(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void ownAgemthd(String value1)
	{
		Select myageObj=new Select(myage);
		myage.click();
		myageObj.selectByValue(value1);
	}
	
	
	public void fatherAgemthd(String value2)
	{
		Select fatherageObj=new Select(fatherage);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(fatherage));
		
		fatherage.click();
		fatherageObj.selectByValue(value2);
	}
	
	public void motherAgemthd(String value3)
	{
		Select motherageObj=new Select(motherage);
		motherage.click();
		motherageObj.selectByValue(value3);
	}
	
	public void continueAgemthd()
	{
		continuebtn.click();
	}

}
