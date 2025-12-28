package policybazar_PagePackage;
import java.awt.event.KeyEvent;


import java.io.FileInputStream;

import java.time.Duration;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InfoPageClass {
	
	ChromeDriver driver;
	
	@FindBy(xpath="//*[@id=\"fullName\"]")WebElement fullname;
	@FindBy(xpath="//*[@id=\"mobile\"]")WebElement mobile;
	@FindBy(xpath="//*[@id=\"step4ContinueBtn\"]")WebElement continuebtn;
	
	public InfoPageClass(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	

	
	public void datadriven() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\HP\\Desktop\\selenium works\\policybazar.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("PolicyData");
		DataFormatter formatter = new DataFormatter();
		int rowcount=sh.getLastRowNum();
		
		for(int i=2;i<=rowcount;i++)
		{   
			XSSFRow row = sh.getRow(i);

			if (row == null) {
		        System.out.println("Skipping empty row at index: " + i);
		        continue;
		    }
			
			String Full_Name = formatter.formatCellValue(sh.getRow(i).getCell(0));
	        String Mobile_Number = formatter.formatCellValue(sh.getRow(i).getCell(1));
			
            
			System.out.println("Full Name is "+ Full_Name);
			System.out.println("Mobile Number is "+ Mobile_Number);
			
			// Skip rows with no data
		    if (Full_Name.isBlank() && Mobile_Number.isBlank()) {
		        System.out.println("Skipping blank data row at index: " + i);
		        continue;
		    }
			
			driver.navigate().refresh();
			
			
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOf(fullname));
		    wait.until(ExpectedConditions.visibilityOf(mobile));

			
			handleAlertIfPresent();
			
			//fullname.sendKeys(Keys.CONTROL,"a");
			//fullname.sendKeys(Keys.DELETE);
		    //mobile.sendKeys(Keys.CONTROL,"a");
		    //mobile.sendKeys(Keys.DELETE);
		    
		    clearFields();
		    
		    handleAlertIfPresent();
			
			fullname.sendKeys(Full_Name);
			fullname.sendKeys(Keys.TAB);
			
			mobile.sendKeys(Mobile_Number);
			mobile.sendKeys(Keys.TAB);
			
			
			wait.until(ExpectedConditions.elementToBeClickable(continuebtn)).click();
			
			handleAlertIfPresent();
			
			 // MOCK next page directly after click
            System.out.println("Mocking navigation to next page for: " + Full_Name);
            driver.get("https://health.policybazaar.com/ped?mocked=true");
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("mocked=true"));
            break;
            
		    
            //boolean alertShown = handleAlertIfPresent();
            //if (alertShown) {
            //   System.out.println("Navigation blocked for: " + Full_Name);
            //   System.out.println("Mocking navigation to next page...");
            //   driver.get("https://health.policybazaar.com/ped?mocked=true");
             //  Thread.sleep(2000);
            //}
 
        }
	}
	
	 public void clearFields() {
	        fullname.sendKeys(Keys.CONTROL, "a");
	        fullname.sendKeys(Keys.DELETE);

	        mobile.sendKeys(Keys.CONTROL, "a");
	        mobile.sendKeys(Keys.DELETE);
	    }


	public boolean handleAlertIfPresent() 
	{
	    try 
	    {
	    	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(3));
	        wait1.until(ExpectedConditions.alertIsPresent());
	    	
	        Alert alert = driver.switchTo().alert();
	        System.out.println("Alert text: " + alert.getText());
	        alert.accept();
	        return true;
	    } catch (Exception e)
	    {
	        return false;
	    }
	}
	
	
}

