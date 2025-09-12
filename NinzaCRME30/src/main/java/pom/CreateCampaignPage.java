package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "campaignName")
	private WebElement CampaignName;

	@FindBy(name = "campaignStatus")
	private WebElement CampaignStatus;

	@FindBy(name = "targetSize")
	private WebElement CampaignTarget;

	@FindBy(name = "expectedCloseDate")
	private WebElement Expecteddate;

	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createCampaignbtn;

	public WebElement getCampaignName() {
		return CampaignName;
	}

	public WebElement getCampaignStatus() {
		return CampaignStatus;
	}

	public WebElement getCampaignTarget() {
		return CampaignTarget;
	}

	public WebElement getExpecteddate() {
		return Expecteddate;
	}

	public WebElement getCreateCampaignbtn() {
		return createCampaignbtn;
	}

}
