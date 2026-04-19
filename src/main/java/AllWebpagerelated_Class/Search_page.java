package AllWebpagerelated_Class;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Search_page {
	

	WebDriver driver;
	WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(50));

	// declaration
      @FindBy(id = "twotabsearchtextbox")
	private WebElement searchfied1;

	// step2 initilizing

	public Search_page(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	// utilization webelement
	public void search2() {
		
		wt.until(ExpectedConditions.elementToBeClickable(searchfied1));
		searchfied1.sendKeys("shoes"+Keys.ENTER);
		
	}

}
