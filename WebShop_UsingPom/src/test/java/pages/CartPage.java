package pages;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class CartPage {

    WebDriver driver;

    @FindBy(xpath = "//td[@class='product']/a")
    List<WebElement> cartItems;

    @FindBy(xpath = "(//input[@name='removefromcart'])[1]")
    WebElement removeCheckbox;

    @FindBy(name = "updatecart")
    WebElement updateCartBtn;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void displayCartItems() {
    	System.out.println("                  ");
        System.out.println("===== ITEMS IN CART =====");
        
        for (WebElement item : cartItems) {
            System.out.println(item.getText());
        }
    }

    public void removeFirstItem() {

        removeCheckbox.click();
        updateCartBtn.click();

        System.out.println("First item removed from cart");
    }

    public int getCartItemCount() {
        return cartItems.size();
    }
}