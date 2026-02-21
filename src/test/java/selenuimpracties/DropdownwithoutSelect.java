package selenuimpracties;

import java.security.PublicKey;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.json.StaticInitializerCoercer;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropdownwithoutSelect {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		Dropdownoptions(driver,"Gmail");
	}
		public static void  Dropdownoptions(WebDriver driver,String options) throws InterruptedException{
		WebElement Dropdown=driver.findElement(By.cssSelector("button.dropbtn"));
		Dropdown.click();
		Thread.sleep(10000);
		
		List<WebElement> Dropdownoptions =driver.findElements(By.xpath("//div[@id='myDropdown']/a"));
		
		for(WebElement opt : Dropdownoptions){
		    if(opt.getText().equals(options)){
		        opt.click();
		        break;
		    }
		}
		
	}

}
