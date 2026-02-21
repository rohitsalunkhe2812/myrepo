package selenuimpracties;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AdvanceActionsSelenium {

	public static void main(String[] args) throws InterruptedException {
	   WebDriver driver=new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	   driver.get("https://www.google.com/");
	   driver.manage().window().maximize();
	   
	   Actions action=new Actions(driver);
	   WebElement  searchbox = driver.findElement(By.cssSelector("textarea[aria-controls='Alh6id']"));
	   
	   action.click(searchbox).build().perform();
	   
	   // keyboard Actions
	   
	   action.keyDown(searchbox, "a").keyUp("a").build().perform();
	   
	   Thread.sleep(5000);
	   action.keyDown(searchbox, Keys.BACK_SPACE);
	   
	   action.keyDown(Keys.SHIFT).keyDown(searchbox, "a").keyUp(Keys.SHIFT).keyUp("a").build().perform();
	   
	   Thread.sleep(5000);
	   
	   // Mouse overing action 
	   
	   action.moveToElement(driver.findElement(By.cssSelector("a[aria-label='Google apps']"))).build().perform();
	   
	   Thread.sleep(5000);
	   
	   //scrolling action 
	   
	   driver.navigate().to("https://omayo.blogspot.com/");
	   
	   action.scrollToElement(driver.findElement(By.cssSelector("input[name='userid']"))).build().perform();
	   Thread.sleep(2000);
	   
	   // Drag and Drop Action
	   
	   driver.navigate().to("https://jqueryui.com/droppable/");
	   Thread.sleep(2000);
	   
	   driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
	 
	   WebElement source =driver.findElement(By.cssSelector("div[id='draggable'] p"));
	   WebElement target = driver.findElement(By.cssSelector("div#droppable"));
	   
	   
	   action.dragAndDrop(source, target).build().perform();
	   
	   Thread.sleep(5000);
	   driver.quit();
	   
	   
	   

	}

}
