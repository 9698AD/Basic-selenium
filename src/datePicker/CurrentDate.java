package datePicker;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CurrentDate {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/datePick?sublist=0&scenario=1");
		driver.findElement(By.xpath("//div[@class='relative flex items-center justify-between border-//*[name()='svg']")).click();

	}

}
