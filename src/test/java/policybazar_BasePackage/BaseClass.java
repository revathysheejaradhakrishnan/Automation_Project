package policybazar_BasePackage;

import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import policybazar_PagePackage.AgePageClass;
import policybazar_PagePackage.CityPageClass;
import policybazar_PagePackage.HomePageClass;
import policybazar_PagePackage.InfoPageClass;
import policybazar_PagePackage.MedicalHstryPageClass;
import policybazar_PagePackage.PlanPageClass;

public class BaseClass {

	public static ChromeDriver driver;
	public HomePageClass homeObj;
	public AgePageClass ageObj;
	public CityPageClass cityObj;
	public InfoPageClass infoObj;
	public MedicalHstryPageClass medObj;
	public PlanPageClass planObj;

	@BeforeTest
	public void setUpMthd() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(100));
		driver.get("https://health.policybazaar.com/?new=1&offerid=6&utm_source=google_brand&utm_medium=cpc&utm_term=Policybazaar+health+insurance&utm_campaign=PolicyBazaar_Health_Exact00Health_Insurance&gad_source=1&gad_campaignid=346719062&gbraid=0AAAAADwVZjJfmdwUVvjPcASThsRXrIviy&gclid=EAIaIQobChMIndaX5PrBkQMVfqNmAh0QRwSKEAAYASAAEgJZpvD_BwE");
		driver.manage().window().maximize();
	}

	@BeforeMethod
	public void objCreationMthd() {
		homeObj = new HomePageClass(driver);
		ageObj = new AgePageClass(driver);
		cityObj = new CityPageClass(driver);
		infoObj = new InfoPageClass(driver);
		medObj = new MedicalHstryPageClass(driver);
		planObj = new PlanPageClass(driver);
	}

}
