package policybazar_TestPackage;

import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;

public class InfoPage_TestClass extends BaseClass {
	
	@Test(priority=0)
	public void initialTest()
	{
		homeObj.gender("female");
		homeObj.selectMember();
		homeObj.continueclick();
		ageObj.ownAgemthd("27");
		ageObj.fatherAgemthd("58");
		ageObj.motherAgemthd("52");
		ageObj.continueAgemthd();
		cityObj.citySelection("Alappuzha");
		
	}

	
	@Test(priority=1)
	public void infoAddingTest() throws Exception
	{
		infoObj.datadriven();
	}
}
