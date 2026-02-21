package selenuimpracties;



import java.io.File;
import java.io.IOException;
import java.util.function.BooleanSupplier;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webelemetmethods {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		WebDriverManager.chromedriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		// getAttribute Method 
		 WebElement TextAreaField=  driver.findElement(By.cssSelector("#ta1"));
		String  AttributeValue=TextAreaField.getAttribute("cols");
		System.out.println("Attribute Value of cols= " +AttributeValue);
		
		System.out.println("#########################################################");
		
		//isDisplayed() method
		WebElement textDisplayedWithDelay = driver.findElement(By.cssSelector("#delayedText"));
		System.out.println("Is The Text displayed = " + textDisplayedWithDelay.isDisplayed());
		
		Thread.sleep(10000);
		
		System.out.println("Is The Text displayed = " + textDisplayedWithDelay.isDisplayed());
		
		System.out.println("#########################################################");
		
		//getCssValue(attributeValue) Method
		
		WebElement DropdownButton = driver.findElement(By.cssSelector("button.dropbtn"));
		String cssValue = DropdownButton.getCssValue("background-color");
		System.out.println(cssValue);
		
		
		
		// getScreenshotAs Method
		
		WebElement DropdownButton1 = driver.findElement(By.cssSelector("button.dropbtn"));
		
		File file = DropdownButton1.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("src/test/resources/dropdown.png"));
		
		// getSize() Method
		
		org.openqa.selenium.Dimension ButtonSize = DropdownButton.getSize();
		
		System.out.println("Height of the Button = "+ButtonSize.height);
		System.out.println("Width of the Button = "+ButtonSize.width);
		
		System.out.println("#########################################################");
		
		// getTagName() Method
		
		 WebElement Button2 = driver.findElement(By.cssSelector("#but2"));
		 
		 String ButtoneName=Button2.getTagName();
		 System.out.println("TagName of the Element="+ButtoneName);
		 
		 System.out.println("#########################################################");
		 
		 // getText() Method
		
		 String Textname=Button2.getText();
		 System.out.println("Name OF THE Button2 ="+Textname);
		 
		 System.out.println("#########################################################");
		 
		 // sendKeys Method
		 
		 TextAreaField.sendKeys("Rohit");
		 
		 System.out.println("#########################################################");
		 
		 // isEnabled() Method
		 System.out.println("Button 1 is enabled = " + Button2.isEnabled());
		
		 WebElement Buttone1=driver.findElement(By.cssSelector("#but1"));

		System.out.println("Button 1 is enabled = " + Buttone1.isEnabled());
		
		System.out.println("#########################################################");
		
		// isSelected() Method
		
		System.out.println("Orange CheckBox  selected = "+driver.findElement(By.cssSelector("#checkbox1")).isSelected());
		   
		System.out.println("Bike radio button is selected = "+ driver.findElement(By.cssSelector("input[value='Bike']")).isSelected());
		 
		
		driver.close();
		
		
	}

}
