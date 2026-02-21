package selenuimpracties;

import java.time.Duration;
import java.util.ArrayList;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpractice.singleselectdropdown;
import util.Utilities;

public class UserRegistration {

	public static void main(String[] args) throws InvalidFormatException {
	
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

		driver.get(Utilities.getProperty("url"));

		driver.manage().window().maximize();

		ArrayList<Object> alist = Utilities.readExcelData("urdata");

		driver.findElement(By.xpath("//a[text()='REGISTER']")).click();

		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(alist.get(0).toString());
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(alist.get(1).toString());
		driver.findElement(By.xpath("//input[@name='phone']")).sendKeys(alist.get(2).toString());
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(alist.get(3).toString());
		driver.findElement(By.xpath("//input[@name='address1']")).sendKeys(alist.get(4).toString());
		driver.findElement(By.xpath("//input[@name='city']")).sendKeys(alist.get(5).toString());
		driver.findElement(By.xpath("//input[@name='state']")).sendKeys(alist.get(6).toString());
		driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys(alist.get(7).toString());
		
	
	WebElement	dropdown=driver.findElement(By.xpath("//select[@name='country']"));
	
		Select select =new Select(dropdown);
		
		select.selectByContainsVisibleText("INDIA");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(alist.get(8).toString());
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(alist.get(9).toString());
		
		driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys(alist.get(10).toString());
		
		
	}
	

}
