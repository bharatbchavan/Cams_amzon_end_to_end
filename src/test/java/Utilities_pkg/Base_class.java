package Utilities_pkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base_class extends Lister_logic{

	@Parameters("Browser")
	@BeforeMethod
	public void launchbrowser(String numberofbrowser) {
		if(numberofbrowser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		
		if(numberofbrowser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			}
		
		if(numberofbrowser.equalsIgnoreCase("firfox")) {
			driver=new FirefoxDriver();
			}
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		
	}
	
	@AfterMethod
	public void closedb() {
		
		//driver.quit();
	}
}
