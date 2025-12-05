package tekPyramid_Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_with_AutoSuggestion_dropdown {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://demowebshop.tricentis.com/");
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
//		driver.findElement(By.id("small-searchterms")).sendKeys("Compu");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[contains(text(),'Build your own computer')]")).click();
		
		driver.findElement(By.name("q")).sendKeys("puma");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[contains(text(),'puma')])[2]")).click();

	}

}
