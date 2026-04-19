package AllWebpagerelated_Class;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class All_shoes_page {

    WebDriver driver;
    WebDriverWait wt;

    // ================= LOCATORS =================

  

    // ✅ Correct product locator
    @FindBy(xpath = "(//div[@class='a-section aok-relative s-image-tall-aspect'])[1]")
    private WebElement firstshoes;

    // ================= CONSTRUCTOR =================

    public All_shoes_page(WebDriver driver) {
        this.driver = driver;
        this.wt = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ================= METHODS =================


   

    public void clickonfirstproduct() {

        wt.until(ExpectedConditions.visibilityOfAllElements(firstshoes));
        firstshoes.click();
        
        Set<String>  allwindow=driver.getWindowHandles();
        
        System.out.println(allwindow.size());
        
        Iterator<String>abc=allwindow.iterator();
        
        String win1=abc.next();
        String win2=abc.next();
        
        driver.switchTo().window(win2);
        
        }
    }
