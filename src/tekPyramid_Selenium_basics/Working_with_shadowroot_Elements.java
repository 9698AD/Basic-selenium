package tekPyramid_Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_shadowroot_Elements {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(1000);
		
		//driver.findElement(By.xpath("(//div[contains(text(),'Explore more')])[1]")).click();
		driver.findElement(By.xpath("//section[contains(text(),'Shadow Root Elements')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//section[contains(text(),'Shadow Root')])[2]")).click();
		
		Thread.sleep(1000);
		
		//Shadow host--Identify shadow host
		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		Thread.sleep(1000);
		shadow_host.findElement(By.cssSelector( "input[type='text']")).sendKeys("Parthasarathi");
		
		SearchContext shadow_host_password = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		Thread.sleep(1000);
		shadow_host_password.findElement(By.cssSelector("input[type='text']")).sendKeys("Das");
		

	}

}
