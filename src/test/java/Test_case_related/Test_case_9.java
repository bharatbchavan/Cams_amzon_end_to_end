package Test_case_related;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import AllWebpagerelated_Class.Add_to_cart_page;
import AllWebpagerelated_Class.Address_page;
import AllWebpagerelated_Class.All_shoes_page;
import AllWebpagerelated_Class.Home_page;
import AllWebpagerelated_Class.Login_page;
import AllWebpagerelated_Class.Search_page;
import Utilities_pkg.Base_class;
import Utilities_pkg.Lister_logic;
import Utilities_pkg.Rtry_logic;
@Listeners(Lister_logic.class)
public class Test_case_9 extends Base_class{
	
	@Test(retryAnalyzer = Rtry_logic.class)
	public void selectquentity() {
		
		Home_page m= new Home_page(driver);
		Reporter.log("mouse hover on sign is option");
		m.moushover(driver);
		m.clikonwe();
		
		Login_page loh=new Login_page(driver);
		loh.insertthevalue();
		loh.clickonl();
		loh.passwordfield();
		loh.clickonsignCTA();
		Reporter.log("Logged amazon");
		
		Search_page f=new Search_page(driver);
		f.search2();
		Reporter.log("seached products");
		
		
		All_shoes_page f1=new All_shoes_page(driver);
		Reporter.log("clicked 3nd shoes the value in pass");
		f1.clickonfirstproduct();
		
		Add_to_cart_page wp=new Add_to_cart_page(driver);
		
		//wp.clickonqty();
		wp.selectShoesColor();
		Reporter.log("selected 2ndshoes color");
		//Add_to_cart_page wp1=new Add_to_cart_page(driver);
		wp.clickFirstColor();
		Reporter.log("selected 1ndshoes color");
		
		//tc-7
		wp.clickBuyNow();
		Reporter.log("clicked on buy now button");
		
		//TC-8
		
	/*	Address_page v9=new Address_page(driver);
	v9.clickonaddaddresscta();	
	Reporter.log("clicked on add new delivery address");
	
	//TC-9
	/*v9.Autofill();
	Reporter.log("clicked on autofill pop up");	
	
	*/
	}

	

}
