package implmentationOfPropAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProduct {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("./src\\test\\resources\\commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);

		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");

		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\E30.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Sheet3");
		String PRODUCTNAME = sh.getRow(1).getCell(0).getStringCellValue();
		String DROPDOWN1 = sh.getRow(1).getCell(1).getStringCellValue();
		String QUANTITY = sh.getRow(1).getCell(2).getStringCellValue();
		String PRICE = sh.getRow(1).getCell(3).getStringCellValue();
		String DROPDOWN2 = sh.getRow(1).getCell(4).getStringCellValue();
		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);

		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		Random random = new Random();
		int randomcount = random.nextInt(1000);
		
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCTNAME + randomcount);

		WebElement dropdown1 = driver.findElement(By.name("productCategory"));
		Select sel = new Select(dropdown1);
		sel.selectByVisibleText(DROPDOWN1);

		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);

		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);

		WebElement dropdown2 = driver.findElement(By.name("vendorId"));
		Select sel1 = new Select(dropdown2);
		sel1.selectByVisibleText(DROPDOWN2);

		driver.findElement(By.xpath("//button[text()='Add']")).click();

		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if (msg.contains(PRODUCTNAME)) {
			System.out.println("product are created");
		} else {
			System.out.println("product not created");
		}

		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		WebElement logout = driver.findElement(By.xpath("//div[text()='Logout ']"));
		act.moveToElement(logout).click().perform();
		driver.quit();

	}

}
