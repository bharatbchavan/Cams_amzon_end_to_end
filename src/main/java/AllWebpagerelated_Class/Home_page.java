package AllWebpagerelated_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_page {
	WebDriver driver;//---sychrinization and assertion
	
	WebDriverWait wt= new WebDriverWait(driver,Duration.ofSeconds(10));
	//declaration locating webelement using findby annotation
	@FindBy(xpath = "//span[text()='Hello, sign in']")
	private WebElement hover;
	
	@FindBy(xpath = "(//span[text()='Sign in'])[1]")
	private WebElement clickon;
	
	//initilization
	
	public Home_page(WebDriver driver){
		//PageFactory.initElements(b,this);
		PageFactory.initElements(driver, this);
		
	}
	
	//utilization webelement
	public void moushover(WebDriver driver) {
		wt.until(ExpectedConditions.visibilityOf(hover));
		Actions act = new Actions(driver);
		act.moveToElement(hover).perform();
		
		
		}
	
	public void clikonwe() {
		wt.until(ExpectedConditions.elementToBeClickable(clickon));
		clickon.click();
	}
}