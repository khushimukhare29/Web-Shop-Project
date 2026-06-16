package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ScreenshotUtil;

public class PlaceOrderTest extends BaseTest {

    @Test
    public void verifyMultipleProductSearch() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Login
        login.login("khushimukhare2@gmail.com", "khushi@80");
        System.out.println("Logged in successfully");

        Thread.sleep(2000);

        // Search First Product
        home.searchProduct("Laptop");
        Thread.sleep(2000);
        home.addToCart();
        System.out.println("Laptop added to cart");

        Thread.sleep(2000);

        // Go back to home page
        driver.navigate().back();

        wait.until(d -> d.getTitle().contains("Demo Web Shop"));

        // Search Second Product
        home.searchProduct("Book");
        Thread.sleep(2000);

        home.addToCart();
        System.out.println("Book added to cart");
       
        // Open Cart
        home.openCart();
        
        // Display Cart Items
        cart.displayCartItems();
        
     // Screenshot after adding items
        ScreenshotUtil.captureScreenshot(driver, "Cart_With_Two_Items");
        System.out.println("Total Items in Cart: " + cart.getCartItemCount());
        
        Thread.sleep(2000);
        
        // Remove First Item
        cart.removeFirstItem();

        Thread.sleep(2000);

        // Display Remaining Items
        cart.displayCartItems();

     // Screenshot after removing one item
        ScreenshotUtil.captureScreenshot(driver, "Cart_After_Removal");
        System.out.println("Screenshot captured after removing one item from cart");

        // Logout
        home.logout();

        ScreenshotUtil.captureScreenshot(driver, "Logout_Page");
        
        System.out.println("Logged out successfully");

        // Validation
        Assert.assertTrue(driver.getTitle().contains("Demo Web Shop"));

        System.out.println("Test Passed");
    }
}