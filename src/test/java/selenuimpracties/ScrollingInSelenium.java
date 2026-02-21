package selenuimpracties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollingInSelenium {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();
		JavascriptExecutor  js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 600);");
		
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0, 0);");
		
		WebElement enteruserid =driver.findElement(By.xpath("//form[@name='form1']/input[1]"));
		
		js.executeScript("arguments[0].scrollIntoView(true);", enteruserid);
		
	     Thread.sleep(10000);
		enteruserid.sendKeys("Rohit...");
		
		Thread.sleep(10000);
		
		js.executeScript("window.scrollTo(document.body.scrollWidth, document.body.scrollHeight)");
		
		Thread.sleep(2000);
		driver.close();

	}

}
