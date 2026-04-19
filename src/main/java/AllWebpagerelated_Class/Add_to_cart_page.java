package AllWebpagerelated_Class;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class Add_to_cart_page {

    WebDriver driver;
    WebDriverWait wt;

    // Color selection
    @FindBy(xpath = "(//span[@id='color_name_1'])[1]")
    private WebElement clickOnColor;

    // First color option
    @FindBy(xpath = "(//input[@name='8'])[1]")
    private WebElement firstColor;

    // Buy Now button 
    @FindBy(id = "buy-now-button")
    private WebElement buyNowBtn;

    // Constructor
    public Add_to_cart_page(WebDriver driver) {
        this.driver = driver;
        this.wt = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // Select color
    public void selectShoesColor() {
        wt.until(ExpectedConditions.elementToBeClickable(clickOnColor)).click();
        Reporter.log("Clicked on color dropdown");
    }

    // Click first color
    public void clickFirstColor() {
        wt.until(ExpectedConditions.elementToBeClickable(firstColor)).click();
        Reporter.log("Selected first color");
    }

    // Click Buy Now
    public void clickBuyNow() {
        try {
            wt.until(ExpectedConditions.elementToBeClickable(buyNowBtn)).click();
        } catch (Exception e) {
           
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", buyNowBtn);
        }
        Reporter.log("Clicked on Buy Now");
    }
}