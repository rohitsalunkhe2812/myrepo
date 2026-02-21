package selenuimpracties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumPr1 {

	public static void main(String[] args) {
		//WebDriver driver1 = new ChromeDriver();
		WebDriver driver1 = new EdgeDriver();
		WebDriverManager.chromedriver().setup();
		WebDriverManager.edgedriver().setup();
		driver1.get("https://omayo.blogspot.com/");
		driver1.manage().window().maximize();
	
		/*
		 * // using locator id driver1.findElement(By.id("ta1")).sendKeys("Tablet");
		 * 
		 * // using locator id linktext
		 * driver1.findElement(By.linkText("Page One")).click();
		 * 
		 * // using locator name
		 * driver1.findElement(By.name("userid")).sendKeys("admin123");
		 * driver1.findElement(By.name("pswrd")).sendKeys("admin1234");
		 * 
		 * // using locator className
		 * driver1.findElement(By.className("gsc-input")).sendKeys("mobile");
		 * 
		 * //get the No of Text box List<WebElement> textareas
		 * =driver1.findElements(By.tagName("textarea"));
		 * System.out.println(textareas.size());
		 */
			
//driver1.findElement(By.xpath("//a[@href=\"https://omayo.blogspot.com/2013/05/page-one.html\"]"));
	driver1.findElement(By.xpath( "//button[text()='Button2']")).click();
	driver1.findElement(By.xpath("//button[@id='but2']")).click();
	}

}
