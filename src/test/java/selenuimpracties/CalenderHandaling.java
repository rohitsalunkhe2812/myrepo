package selenuimpracties;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CalenderHandaling {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/datepicker/#localization");

		driver.manage().window().maximize();

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));

		WebElement language = driver.findElement(By.xpath("//select[@id='locale']"));

		// language.click();

		Select select = new Select(language);

		select.selectByContainsVisibleText("English");

		String monthandyear = driver.findElement(By.cssSelector("span.ui-datepicker-month")).getText();

		CalenderHandaling.futuredatepicker("26", "March", "2026");
		Thread.sleep(5000);
		CalenderHandaling.pastdatepicker("26", "January ", "2026");

	}

	public static void futuredatepicker(String date, String month, String year) throws InterruptedException {

		driver.findElement(By.cssSelector("input#datepicker")).click();

		Thread.sleep(2000);

		while (true) {

			String monthAndYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();

			if (monthAndYear.contains(month) && monthAndYear.contains(year)) {
				break;
			}

			driver.findElement(By.xpath("//span[text()='Next']")).click();
		}

		List<WebElement> dates = driver.findElements(By.cssSelector("a[data-date]"));

		for (WebElement opn : dates) {
			String listdate = opn.getText();
			if (listdate.contains(date)) {
				opn.click();
			}
		}
	}

	public static void pastdatepicker(String date, String month, String year) throws InterruptedException {

		driver.findElement(By.cssSelector("input#datepicker")).click();

		Thread.sleep(2000);

		while (true) {

			String monthAndYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();

			if (monthAndYear.contains(month) && monthAndYear.contains(year)) {
				break;
			}

			driver.findElement(By.cssSelector("a[class='ui-datepicker-prev ui-corner-all']")).click();
		}

		List<WebElement> dates = driver.findElements(By.cssSelector("a[data-date]"));

		for (WebElement opn : dates) {
			String listdate = opn.getText();
			if (listdate.contains(date)) {
				opn.click();
			}
		}

	}
}
