package policybazar_TestPackage;

import org.testng.annotations.Test;

import policybazar_BasePackage.BaseClass;

public class PlanPage_TestClass extends BaseClass {
	
	@Test(priority=0)
	public void initialTest() throws Exception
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
	public void initial2Test()
	{
		String conditionNames = "Any surgery, Blood Pressure, Heart Disease";
        medObj.medicalConditions(conditionNames);
		medObj.plan();
		medObj.navigation();
	}
	
	@Test(priority=4)
	public void bookhomeVisitTest()
	{
		planObj.homevisit();
	}
	
	@Test(priority=2)
	public void howItWorksTest()
	{
		planObj.homevisitWorks();
	}
	
	@Test(priority=3)
	public void disclaimerTest()
	{
		planObj.disclamermthd();
	}
	
   @Test(priority=5)
   
   public void mockNavigationTest()
   {
	   planObj.navigation();
   }

}
