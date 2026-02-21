package selenuimpracties;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SingleSelectionDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		WebDriverManager.chromedriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement Dropdown = driver.findElement(By.cssSelector("#drop1"));
		
		Select select = new Select(Dropdown);
		
		// getAllSelectedOptions() method  used when multiple option selected by default
		
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();

		for (WebElement selectedOption : allSelectedOptions) {
			System.out.println(selectedOption.getText());
		}
		
		System.out.println("######################################################");
		
		// getFirstSelectedOption() Method 
		
		WebElement firstSelectedOption = select.getFirstSelectedOption();
		
		System.out.println("######################################################");
		
		System.out.println("First selected option = " + firstSelectedOption.getText());
		
		System.out.println("######################################################");
		
		// getOptions() Method
		
		List<WebElement> allOptionsFromDropdown = select.getOptions();

		for (WebElement opt : allOptionsFromDropdown) {
			System.out.println(opt.getText());
		}
			System.out.println("######################################################");
			
			//isMultiple() Method
			System.out.println("Is multi selection allowed = " + select.isMultiple());
			
			
			System.out.println("######################################################");
			
			
			select.selectByContainsVisibleText("4");

			Thread.sleep(3000);

			select.selectByIndex(3);

			Thread.sleep(3000);

			select.selectByValue("def");

			Thread.sleep(3000);

			select.selectByVisibleText("Older Newsletters");
			
			
		}
		
	}


