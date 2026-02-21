package seleniumpractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SwitchTabUsingselenium {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   
		   driver.get("https://omayo.blogspot.com/");
		   
		   driver.manage().window().maximize();
		   
		   WebElement selniumlink =driver.findElement(By.cssSelector("#selenium143"));
		 String ParentWindow = driver.getWindowHandle();
		   
		   selniumlink.click();
		   
		   Set<String> winowsids =driver.getWindowHandles();
		   
		   for(String window:winowsids) {
			   driver.switchTo().window(window);
			   /*if(driver.getWindowHandle().equals(ParentWindow)) {
				   driver.switchTo().window(window);
				   break;*/
			   }
		   
		   
		   //driver.switchTo().window(null);
		   
		 
		   
		   System.out.println(driver.getTitle());
		   
		   driver.findElement(By.cssSelector("img[src='https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhW6kmyWWC02ctFzJH_OAU6HfP0dJnxY7uc7VexsbczI_SwoyQP3BTpuJAwBz5hbTEdpoVtG3pTZLxz0E3ULse-1rFQGRs6ZC4wxaUQqzS_WhSWGuvZGBOZ_NnhZWNLAh_xfi2yEEy6oe__Y1zAwhrfGp3bkXd3Zn6lEyui6dAVzPk_T4_PwwhstlcrJsCf/s291/2024-02-17_133409.png']")).click();
		   
		   Actions action= new Actions(driver);
		   
		   Thread.sleep(5000);
		 //  action.keyDown(Keys.CONTROL).sendKeys(Keys.TAB).keyUp(Keys.CONTROL).build().perform();
           
           
		   
		 //  action.keyDown(Keys.CONTROL).keyDown(Keys.TAB).pause(2000).keyUp(Keys.TAB).pause(2000).keyUp(Keys.CONTROL).build().perform();
		   
		  // System.out.println(driver.getTitle());
		   

	}

}
