package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class CheckoutPage {

    WebDriver driver;

    @FindBy(css = "input.button-1.confirm-order-next-step-button")
    WebElement confirmOrderBtn;

    @FindBy(xpath = "//strong[contains(text(),'successfully processed')]")
    WebElement successMessage;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void confirmOrder() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOf(confirmOrderBtn));
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderBtn));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", confirmOrderBtn);

        confirmOrderBtn.click();
    }

    public String getSuccessMessage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOf(successMessage));

        return successMessage.getText();
    }
}