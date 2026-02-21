package seleniumpractice;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAutomationPractic {

	public static void main(String[] args) {
		
	     WebDriver driver=new ChromeDriver();
	     
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	     driver.get("https://testautomationpractice.blogspot.com/");
	     
	     driver.findElement(By.cssSelector("#Wikipedia1_wikipedia-search-input")).sendKeys("selenium");
	    driver.findElement(By.cssSelector("input[type='submit']")).click();

	     List<WebElement> list=driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']/a"));
	   
	     System.out.println(list.size());
	     
	     for(WebElement linklist:list) {
	    	 linklist.click();
	    	 System.out.println(linklist);
	    	 
	     }
	     
	     Set<String> webid=driver.getWindowHandles();
	     
	     for(String webpage:webid) {
	    	String webpage_Titles= driver.switchTo().window(webpage).getTitle();
	    	System.out.println(webpage_Titles);
	    	 
	     }
	     
	    
	     
	}

}
