package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {

    WebDriver driver;

    @FindBy(id = "small-searchterms")
    WebElement searchBox;

    @FindBy(xpath = "//input[@value='Search']")
    WebElement searchBtn;

    @FindBy(xpath = "(//input[@value='Add to cart'])[1]")
    WebElement addToCartBtn;
    
	@FindBy(xpath = "//span[@class='cart-qty']")
	WebElement cartQty;
	
	@FindBy(linkText = "Log out")
    WebElement logoutLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String product) {
        searchBox.clear();
        searchBox.sendKeys(product);
        searchBtn.click();
    }
    
    @FindBy(linkText = "Shopping cart")
    WebElement shoppingCart;

    public void openCart() {
        shoppingCart.click();
    }

    public void addToCart() {
        addToCartBtn.click();
    }
    public String getCartCount()
    {
    	return cartQty.getText();
    }

    public void logout() {
        logoutLink.click();
    }
}