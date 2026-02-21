package selenuimpracties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practislogintest {

	public static void main(String[] args) {
		//WebDriver driver1 = new EdgeDriver();
		WebDriver driver1 = new ChromeDriver();
		WebDriverManager.chromedriver().setup();
		WebDriverManager.edgedriver().setup();
		driver1.get("https://practicetestautomation.com/practice-test-login/");
		driver1.findElement(By.name("username")).sendKeys("student");
		driver1.findElement(By.name("password")).sendKeys("Password123");
		
		
		//driver1.findElement(By.className("btn")).click();
		//driver1.findElement(By.name("Submit")).click();
		driver1.findElement(By.id("submit")).click();
		
	}

}
