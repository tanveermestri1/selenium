package seleniumpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AirIndia 
{
	public static void main(String[] args) throws InterruptedException
	{
		
		ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.airindia.com/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 Thread.sleep(3000);
		 
	WebElement e1=	 driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
		 
	e1.click();
		
		//one way button is under shadow root so need to use JSE
	String jspath="return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio0')";
		JavascriptExecutor js= driver;
	WebElement e2=	(WebElement) js.executeScript(jspath);
	e2.click();
		
		
		
		
		
		
		
		
	}

}
