package selenuimpracties;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaits {

	public static void main(String[] args) {
		

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();
		
	WebElement delayedtext = driver.findElement(By.cssSelector("div#delayedText"));
	       
	         
	         System.out.println("Is text Displayed ="+delayedtext.isDisplayed());
	         
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	         
	         wait.until(ExpectedConditions.visibilityOf(delayedtext));
	         
	         System.out.println("Is text Displayed ="+delayedtext.isDisplayed());

	         
	}

}
