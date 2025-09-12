package implmentationOfPropAndExcel;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebdriverUtility;
import io.github.bonigarcia.wdm.WebDriverManager;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaign {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		PropertyFileUtility plib = new PropertyFileUtility();
		ExcelFileUtility elib = new ExcelFileUtility();
		WebdriverUtility wlib = new WebdriverUtility();
		String BROWSER = plib.toReadtheDataFromProperties("browser");
		String URL = plib.toReadtheDataFromProperties("url");
		String USERNAME = plib.toReadtheDataFromProperties("username");
		String PASSWORD = plib.toReadtheDataFromProperties("password");

		String CAMPAIGN_NAME = elib.toReadDataFromExcel("Sheet1", 1, 0);
		String TARGET_SIZE = elib.toReadDataFromExcel("Sheet1", 1, 1);

		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		wlib.waitforpageToload(driver);
		driver.get(URL);

		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getSignInbtn().click();
		
		//home page 
		HomePage hp=new HomePage(driver);
		hp.getCreateCampaign().click();
		
		//createCampaign
		CreateCampaignPage cmp=new CreateCampaignPage(driver);
		cmp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		cmp.getCampaignTarget().clear();
		cmp.getCampaignTarget().sendKeys(TARGET_SIZE);
		cmp.getCreateCampaignbtn().click();
		
		//validation
		WebElement toastmsg = hp.getToastmsg();
		wlib.waitforvisibilityofElement(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(CAMPAIGN_NAME)) {
			System.out.println("campaign created");
		} else {
			System.out.println("campaign not created");
		}
		WebElement icon = hp.getUsericon();
		wlib.clickOnWebelement(driver, icon);
		hp.getLogout().click();
		driver.quit();

	}

}
