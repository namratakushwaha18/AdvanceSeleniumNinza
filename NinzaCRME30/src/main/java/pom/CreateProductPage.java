package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductPage {

	public CreateProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private	WebElement AddProduct;
	
	@FindBy(name = "productName")
	private	WebElement productName;
	
	@FindBy(name = "productCategory")
	private	WebElement productCategory;
	
	@FindBy(name = "quantity")
	private	WebElement quantity;
	
	@FindBy(name = "price")
	private	WebElement price;
	
	@FindBy(name = "vendorId")
	private	WebElement vendorId;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement AddproductBtn;
	

	public WebElement getAddProduct() {
		return AddProduct;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getPrice() {
		return price;
	}

	public WebElement getVendorId() {
		return vendorId;
	}

	public WebElement getAddproductBtn() {
		return AddproductBtn;
	}

	
	
	
	
}
