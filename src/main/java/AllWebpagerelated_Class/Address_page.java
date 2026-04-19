package AllWebpagerelated_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Address_page {
	WebDriver driver;
	WebDriverWait wt= new WebDriverWait(driver, Duration.ofSeconds(10));
	//declaration
	
	/*/tc-8
	@FindBy(xpath = "//span[@id='add-new-address-desktop-sasp-tango-link']")
	private WebElement clickonaddercta;
	
	//Tc-9
	@FindBy(xpath = "//span[@id='address-ui-widgets-DetectLocationButton']")
	private WebElement clickonautofilloption;
	
	//initilization
	public Address_page(WebDriver driver) {
		
		PageFactory.initElements(driver ,this);
	}*/
	
	/*//tc-8
	//utilization
	public void clickonaddaddresscta() {
		wt.until(ExpectedConditions.elementToBeClickable(clickonaddercta));
		
		clickonaddercta.click();
		
	}*/
	
	/*//tc-9
	public void Autofill() {
		wt.until(ExpectedConditions.elementToBeClickable(clickonautofilloption));
		clickonautofilloption.click();
		
	}*/
}
