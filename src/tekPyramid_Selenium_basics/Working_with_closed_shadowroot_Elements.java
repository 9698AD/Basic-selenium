package tekPyramid_Selenium_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_closed_shadowroot_Elements {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		//Thread.sleep(1000);
		
		driver.findElement(By.xpath("//h1[text()='Login']")).click(); 
		
		Actions act=new Actions(driver);
		Thread.sleep(1000);

		act.sendKeys(Keys.TAB).perform();
		act.sendKeys(Keys.TAB).perform();

	}

}
