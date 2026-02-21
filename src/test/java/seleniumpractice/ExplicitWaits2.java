package seleniumpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaits2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");

		driver.manage().window().maximize();

		WebElement checkbox = driver.findElement(By.cssSelector("input#dte"));

		driver.findElement(By.xpath("//button[@onclick='setTimeout(myFunctionAXD,10000)']")).click();

		System.out.println("is check box Enabled  =" + checkbox.isEnabled());

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(checkbox));

		System.out.println("is check box Enabled =" + checkbox.isEnabled());
	}

}
