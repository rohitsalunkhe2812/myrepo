package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class swigypage {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		

		driver.get("https://www.swiggy.com/search");

		driver.manage().window().maximize();

		WebElement search = driver.findElement(By.cssSelector("input[placeholder='Search for restaurants and food']"));
		
		search.sendKeys("dosa");
		
		
		driver.findElement(By.cssSelector("span._1bpfb")).click();
		
		
		
	}

}
