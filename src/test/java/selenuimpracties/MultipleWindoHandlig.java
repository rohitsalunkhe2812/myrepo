package selenuimpracties;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindoHandlig {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
		
		String parentWindow = driver.getWindowHandle();
		
		driver.findElement(By.cssSelector("#selenium143")).click();
		
		Set<String> allWindows = driver.getWindowHandles();
		
        for(String alltab:allWindows){
        	 driver.switchTo().window(alltab);
				
				  if (driver.getTitle().equals("Selenium143")) {
					  break;
				  }
				 
        }
        	 
        	   WebElement WhatisSelenium=driver.findElement(By.cssSelector("a[href='http://selenium-by-arun.blogspot.com/2012/11/what-is-selenium.html']"));
        	 
        	   System.out.println(WhatisSelenium.getAttribute("href"));
        	   
        	   
        	   driver.switchTo().window(parentWindow);
        	   
        	   driver.findElement(By.cssSelector("#ta1")).sendKeys("Hello.....");
        	   
        }
		
	      
	
		
		
		
		
	}


