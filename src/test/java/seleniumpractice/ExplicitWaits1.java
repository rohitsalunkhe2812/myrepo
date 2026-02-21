package seleniumpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaits1 {

	public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();
		
	WebElement delayedtext = driver.findElement(By.cssSelector("button#myBtn"));
	       
	         driver.findElement(By.xpath("//button[@onclick='setTimeout(myFunctionABC,3000)']")).click();
	         
	         System.out.println("Is Button Enabled  ="+delayedtext.isEnabled());
	         
	       
	         
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	         
	         wait.until(ExpectedConditions.attributeToBeNotEmpty(delayedtext,"disabled"));
	         
	 
	         
	         System.out.println("Is Button Enabled ="+delayedtext.isEnabled());

	}
	

}
