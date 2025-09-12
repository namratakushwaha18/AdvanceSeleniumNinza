package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenewithPom {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Instaloginpage lp=new Instaloginpage(driver);
		lp.getUN().sendKeys("amruta");
		lp.getPWD().sendKeys("123456");
		driver.navigate().refresh();
		lp.getUN().sendKeys("amruta");
		lp.getPWD().sendKeys("123456");
		
	}

}
