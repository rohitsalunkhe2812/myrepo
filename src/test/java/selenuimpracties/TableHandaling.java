package selenuimpracties;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableHandaling {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   
		   driver.get("https://omayo.blogspot.com/");
		   
		   driver.manage().window().maximize();
		   
		 List<WebElement> tablerow=  driver.findElements(By.cssSelector("#table1 tr"));
		 
		 System.out.println("list of all rows in table");
		  
		 for(WebElement list:tablerow) {
			System.out.println(list.getText());
		 }
			System.out.println("**********************************************");
			System.out.println("list of First Row of the table");
			
			List<WebElement> firstrow = driver.findElements(By.xpath("//table[@id='table1']//tbody/tr[1]"));
			for(WebElement firstlist:firstrow) {
				System.out.println(firstlist.getText());
			}

	}

}

