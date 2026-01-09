package policybazar_PagePackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BazarPageClass {
	WebDriver driver;
	
	@FindBy(tagName = "a") List<WebElement> links;
	@FindBy(xpath="/html/body/div[7]/div/div[3]/ul/li[5]")WebElement happy;
	@FindBy(xpath="/html/body/div[7]/div/div[2]/a[1]")WebElement healthCalculators;
	@FindBy(xpath="/html/body/div[7]/div/div[2]/a[2]")WebElement financialCalculators;
	@FindBy(xpath="/html/body/div[9]/div/div[1]")WebElement customerSaying;
	@FindBy(xpath="/html/body/div[9]/div/div[2]/div/button[2]")WebElement rightsideArrow;
	@FindBy(xpath="/html/body/div[9]/div/div[2]/div/button[1]")WebElement leftarrow;
	@FindBy(xpath="//a[contains(text(), 'Know more')]")WebElement knowMore;
	@FindBy(xpath="//*[@id=\"moreMenu\"]/div/div/a")WebElement closebtn;
	@FindBy(xpath="/html/body/main/div[2]/section/div/a/div/div")List<WebElement> typesOfInsurances;
	@FindBy(xpath="/html/body/section/div/div/div/div/div[2]/a") List<WebElement> partners;
	@FindBy(xpath="/html/body/main/div[2]/section/div[13]")WebElement employeeGroupHealthIns;
	@FindBy(xpath="//*[@id=\"MobileNo\"]")WebElement mob;
	@FindBy(xpath="/html/body/main/section[1]/div/section[2]/div[1]/div[2]/button")WebElement viewplan;
	
	//pet insuarnce,, health calculators,, financial calculators,, employees group health insu,,travel insurance, two wheeler insrnce,,
	// got a qs about insurnc ,, fraud,,income tax calc,SIP calculator,term insurance calculator,careers,contact us
	
	

	public BazarPageClass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public int linkvalidation(String urltext) throws Exception 
	{
		int responseCode=0;
		
		try
		{
		
			URI uri = new URI(urltext);
	        URL url = uri.toURL();

	        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	        conn.setRequestMethod("GET");
	        conn.setConnectTimeout(5000);
	        conn.setReadTimeout(5000);
	        conn.connect();

	        responseCode = conn.getResponseCode();
		
		
		}
		catch(Exception e)
		{
			System.out.println("Exception while validating link: " + e.getMessage());
		}
		return responseCode;
		
	}
	
	
	public boolean validateAllLinksOnPage() throws Exception 
	{
	    System.out.println(">>validateAllLinksOnPage() started");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(d -> links.size() > 0);

	    System.out.println("Total links found: " + links.size());
	    boolean brokenFound = false;

	    for (WebElement link : links)
	    {
	        String url = link.getAttribute("href");

	        if (url == null || url.isEmpty() ||url.startsWith("javascript") || url.startsWith("mailto"))
	        {
	            continue;
	        }

	        int responseCode = linkvalidation(url);

	        if ( responseCode>= 400)
	        {
	            System.out.println(" Broken link: " + url + " --> " + responseCode);
	            brokenFound = true;
	        }
	        else
	        {
	            System.out.println(" Valid link: " + url + " --> " + responseCode);
	        }
	    }
	    return brokenFound;
	}
	
	public String pagetitle()
	{
		return driver.getTitle();
		
	}
	
	public void moreAboutPb() throws InterruptedException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    Actions actions = new Actions(driver);

	    js.executeScript("arguments[0].scrollIntoView(true);", knowMore);
	    wait.until(ExpectedConditions.visibilityOf(knowMore));
	    actions.moveToElement(knowMore).perform();
	    actions.moveToElement(happy).perform();
	    System.out.println("The innner text of the hovered element is :"+ happy.getText());
	    knowMore.click();
	    //js.executeScript("arguments[0].click();",knowMore );
	   
	    Thread.sleep(2000);
	    closebtn.click();
	    //js.executeScript("arguments[0].click();",closebtn );
     }
	
	public void customerReview()
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);",customerSaying );
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(customerSaying));
		js.executeScript("arguments[0].click();",rightsideArrow );
		js.executeScript("arguments[0].click();",rightsideArrow );
		js.executeScript("arguments[0].click();",leftarrow );
		js.executeScript("arguments[0].click();",leftarrow );
		js.executeScript("arguments[0].click();",leftarrow );
		//leftarrow.click(); error element click intercepted
		//rightsideArrow.click();
		
		
	}
	
	public void insurancetypesmthd()
	{
		for(WebElement types: typesOfInsurances)
		{
			System.out.println(types.getText());
		}
	}

	
	public void partnermthd()
	{
		System.out.println("The total count of partners of policy bazar :"+ partners.size());
		System.out.println("The titles of partners are :");
		for(WebElement p: partners)
		{
			
			System.out.println(p.getAttribute("title"));
		}
		driver.navigate().refresh();
	}
	
	
	public void healthcalc()
	{
		healthCalculators.click();
	}
	
	public void financialcalc()
	{
		financialCalculators.click();
	}
	
	
	
}
