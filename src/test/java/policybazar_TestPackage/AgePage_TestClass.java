package policybazar_TestPackage;

import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;

public class AgePage_TestClass extends BaseClass{
	
	@Test(priority=0)
	public void memberPageTest()
	{
		homeObj.gender("female");
		homeObj.selectMember();
		homeObj.continueclick();
	}
	
	@Test(priority=1)
	public void selfAgeSelectionTest()
	{
		ageObj.ownAgemthd("27");
	}
	
	@Test(priority=2)
	public void fatherAgeSelectionTest()
	{
		ageObj.fatherAgemthd("58");
	}
	
	@Test(priority=3)
	public void motherAgeSelectionTest()
	{
		ageObj.motherAgemthd("52");
	}
	
	@Test(priority=4)
	public void continueClickingTest()
	{
		ageObj.continueAgemthd();
	}

}
