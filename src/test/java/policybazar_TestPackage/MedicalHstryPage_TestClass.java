package policybazar_TestPackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;

public class MedicalHstryPage_TestClass extends BaseClass {
	
	@Test(priority=0)
	public void initialCaseTest() throws Exception
	{
		homeObj.gender("female");
		homeObj.selectMember();
		homeObj.continueclick();
		ageObj.ownAgemthd("27");
		ageObj.fatherAgemthd("58");
		ageObj.motherAgemthd("52");
		ageObj.continueAgemthd();
		cityObj.citySelection("Alappuzha");
		infoObj.datadriven();
		
	}
	
	@Test(priority=1)
	public void medicalCondTest()
	{
		String conditionNames = "Any surgery, Blood Pressure, Heart Disease";
        medObj.medicalConditions(conditionNames);
	}
	
	@Test(priority=2)
	public void whatsappTest()
	{
		medObj.whatsapptoggle();
	}
	
	@Test(priority=3)
	public void viewplansTest()
	{
		medObj.plan();
		
		
	}
	@Test(priority=4)
	public void navigationTest()
	{
		System.out.println("Mocking navigation to next page");
		medObj.navigation();;
	}

}
