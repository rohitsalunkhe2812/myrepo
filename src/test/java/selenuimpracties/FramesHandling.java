package selenuimpracties;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FramesHandling {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();

		WebElement frame = driver.findElement(By.cssSelector("#navbar-iframe"));
		
		driver.switchTo().frame(frame);
		WebElement Dropdown=driver.findElement(By.cssSelector("select[jsname='c4bvtd']"));
		
		Select select=new Select(Dropdown);
		select.selectByContainsVisibleText("Facebook");
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.cssSelector("#ta1")).sendKeys("Welcome Back...!");
	}

}
