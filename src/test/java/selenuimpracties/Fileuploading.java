package selenuimpracties;

import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Fileuploading {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();
		
		WebElement uploadfile =driver.findElement(By.cssSelector("#uploadfile"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);",uploadfile );
		
		uploadfile.sendKeys("C:\\Users\\Shree\\eclipse-workspace\\com.rohit.java\\src\\test\\resources\\dropdown.png");
		
		Thread.sleep(10000);
		
		driver.close();
		

	}

}
