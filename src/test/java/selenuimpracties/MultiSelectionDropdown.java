package selenuimpracties;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultiSelectionDropdown {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		WebDriverManager.chromedriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement Dropdown = driver.findElement(By.cssSelector("#multiselect1"));
	
		Select select = new Select(Dropdown);
		
		//getAllSelectedOptions() Method
		
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();

		for (WebElement opt : allSelectedOptions) {
			System.out.println(opt.getText());
				
		}
		
		List<WebElement> allOptions = select.getOptions();
		for (WebElement opt : allOptions) {
			System.out.println("Options Avalable for Selection ="+opt.getText());
		}
		System.out.println("##################################################");

		System.out.println("Is Multi Selection allowed = " + select.isMultiple());

		System.out.println("##################################################");
		
		select.selectByIndex(0);

		select.selectByValue("Hyundaix");

		select.selectByVisibleText("Swift");

		select.deselectAll();
		
		
	}

}
