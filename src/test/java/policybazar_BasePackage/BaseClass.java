package policybazar_BasePackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import policybazar_PagePackage.AgePageClass;
import policybazar_PagePackage.BazarPageClass;
import policybazar_PagePackage.CityPageClass;
import policybazar_PagePackage.HomePageClass;
import policybazar_PagePackage.InfoPageClass;
import policybazar_PagePackage.MedicalHstryPageClass;
import policybazar_PagePackage.PlanPageClass;

public class BaseClass {

	public static WebDriver driver;
	public HomePageClass homeObj;
	public AgePageClass ageObj;
	public CityPageClass cityObj;
	public InfoPageClass infoObj;
	public MedicalHstryPageClass medObj;
	public PlanPageClass planObj;
	public BazarPageClass bazarObj;

	@BeforeTest
	public void setUpMthd() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(100));
		driver.get("https://health.policybazaar.com/");		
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
		bazarObj=new BazarPageClass(driver);
	}

}
