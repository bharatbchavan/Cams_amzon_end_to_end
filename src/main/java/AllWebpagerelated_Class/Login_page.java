package AllWebpagerelated_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_page {

	WebDriver driver;
	WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));

	@FindBy(id = "ap_email_login")
	private WebElement Emailornumberfield;

	@FindBy(id = "continue")
	private WebElement continuCTA;
	
	@FindBy(id = "ap_password")
	private WebElement passw;
	
	@FindBy(id = "signInSubmit")
	private WebElement clicksign;

	// step2 initilizing

	public Login_page(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	// utilization webelement
	

	public void insertthevalue() {

		wt.until(ExpectedConditions.visibilityOf(Emailornumberfield));
		Emailornumberfield.sendKeys("9119424390");

	}

	public void clickonl() {
		wt.until(ExpectedConditions.elementToBeClickable(continuCTA));
		continuCTA.click();
	}
	
	public void passwordfield() {
  wt.until(ExpectedConditions.visibilityOf(passw));
		passw.sendKeys("Ayansh@5237");
	}
	
	public void clickonsignCTA() {
		
		wt.until(ExpectedConditions.visibilityOf(clicksign));
		clicksign.click();
		
	}
}
