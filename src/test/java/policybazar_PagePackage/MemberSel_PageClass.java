package policybazar_PagePackage;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MemberSel_PageClass {
	
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/form/section[1]/article/div[1]/div/div[1]/label/span")WebElement male_btn;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/form/section[1]/article/div[1]/div/div[2]/label/span")WebElement female_btn;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/form/section[1]/article/p[2]/a")WebElement moremembers;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/header/section/div[1]")WebElement logo;
	@FindBy(xpath="//*[@id=\"step1ContinueBtn\"]")WebElement continueButton;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/header/section/div[2]")WebElement lang;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/header/div/div/div/span") WebElement close;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/header/div/div/div/div/div") List<WebElement> languagelist;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/form/section[1]/article/div[2]/div[6]/label")WebElement mother;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[1]/form/section[1]/article/div[2]/div[5]/label")WebElement father;
	@FindBy(tagName = "a") List<WebElement> allLinks;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[3]/section/div/div/ul/li")List<WebElement>typeofPlans;
	@FindBy(xpath="//*[@id=\"Public\"]")WebElement typePublic;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/div/div[3]/section/div/div/button")WebElement morePlans;
	@FindBy(xpath="//*[@id=\"__nuxt\"]/header/section/div[1]/a")WebElement linkPolicybazar;


    
	public MemberSel_PageClass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	public void gender(String gender)
	{
		if(gender.equalsIgnoreCase("male"))
		{
			male_btn.click();
		}
		else
		{
			female_btn.click();
		}
	}
	
	public boolean logodisplay()
	{
		return logo.isDisplayed();
		
	}
	
	
	
	public String title()
	{
		return driver.getTitle();
		
	}
	
	
	
	public int linkvalidation(String urltext) throws Exception 
	{
		int responseCode=0;
		
		try {

	            if (urltext.startsWith("tel:") ||urltext.startsWith("mailto:") ||urltext.startsWith("javascript:")) {

	                System.out.println("Skipped non-http link: " + urltext);
	                return -1;
	         }
		
		URI obj=new URI(urltext);
		URL link=obj.toURL();
		HttpURLConnection conn=(HttpURLConnection)link.openConnection();
		conn.setRequestMethod("GET");
		//Add User-Agent to avoid 403 Forbidden
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
		conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.connect();
		responseCode=conn.getResponseCode();
		
		
		}
		catch(Exception e)
		{

			System.out.println("Exception while validating link: " + urltext);
            System.out.println("Reason: " + e.getMessage());
		}
		return responseCode;
			
	}
	
	
	public boolean validateAllLinksOnPage() throws Exception
	{
		boolean brokenFound=false;
		System.out.println(" validateAllLinksOnPage() method started");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(driver -> allLinks.size() > 0);

	    System.out.println("Total links found: " + allLinks.size());
	    
	    int validCount = 0;
        int brokenCount = 0;
        int unreachableCount = 0;

	    for (WebElement link : allLinks)
	    {
	        String url = link.getAttribute("href");
	        int code = linkvalidation(url);

	        if (url == null || url.isEmpty()) {
                continue;
            }

       
            if (code == -1) {
                continue;
            }

            if (code == 0) {
                System.out.println("Unreachable link: " + url);
                unreachableCount++;
            }
            else if (code >= 400) {
                System.out.println("Broken link: " + url + " --> " + code);
                brokenCount++;
            }
            else {
                System.out.println("Valid link: " + url + " --> " + code);
                validCount++;
            }
            
        }

        System.out.println("Valid Links       : " + validCount);
        System.out.println("Broken Links      : " + brokenCount);
        System.out.println("Unreachable Links : " + unreachableCount);
        return brokenFound;
    }
	    
	
	public int validateHomePageMainLink() throws Exception
    {
        String currenturl = driver.getCurrentUrl();
        System.out.println(currenturl);
        return linkvalidation(currenturl);
    }
	
	
	
	public void moreMembers()
	{
		moremembers.click();
	}
	
	
	public void selectMember()
	  {
		father.click();
		mother.click();
	

	}
	
	public void continueclick()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
	}
	
	public String language()
	{
		return lang.getText();
	}
	
	public void selectLanguage(String languageName)
	{
	    lang.click();

	    for (WebElement lang : languagelist)
	    {
	        if (lang.getText().equalsIgnoreCase(languageName))
	        {
	            lang.click();
	            System.out.println("Language changed to " + languageName);
	            break;
	        }
	    }
	}

	
	public void countOfLanguages()
	{
	    lang.click();
	    System.out.println("Total languages available: " + languagelist.size());
	}
	
	public void plantypes()
	{
		for (WebElement plan : typeofPlans) {
	        String planName = plan.getText().trim();
	        System.out.println("Plan Name: " + planName);

	        if ( planName.equalsIgnoreCase("Family Plan") || planName.equalsIgnoreCase("Senior Citizen")) 
	        {

	            plan.click();
	            break;
	        }
	    }
	}
	
	public void insurertypeChange()
	{
		typePublic.click();
	}
	
	
	public void scrollDown()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,2500)");
		morePlans.click();
	}
	
	public void screensht() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshots/policybazar.png"));
		File s1=logo.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1,new File("./Screenshots/policybazar2.png"));
		System.out.println("Screenshots of scrolled page and logo saved successfully");
	}
	
	public void bazarmthd()
	{
		linkPolicybazar.click();
	}
	
	}
