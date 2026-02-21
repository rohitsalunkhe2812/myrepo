package seleniumpractice;

import java.sql.DriverManager;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class singleselectdropdown {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.testmuai.com/selenium-playground/select-dropdown-demo/");
		driver.manage().window().maximize();
		
		WebElement Dropdown =driver.findElement(By.cssSelector("#select-demo"));
		Select select = new Select(Dropdown);
		
		List<WebElement> drowpdownlist=select.getOptions();
		
		for(WebElement ops:drowpdownlist) {
			System.out.println(ops.getText());
			
			
		}
		
		
		driver.close();
	}

}
