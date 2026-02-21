package selenuimpracties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Seleniumopenbrowser {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 WebDriverManager.chromedriver().setup();
		 driver.get("https://netbanking.hdfcbank.com/netbanking");
		

	

}
}

