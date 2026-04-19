package Utilities_pkg;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Rtry_logic implements IRetryAnalyzer {

	
	int retrycout=1;
	int initialretryco=0;
	
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		
		if(initialretryco<retrycout) {
			
			return false;
		}
		return false;
	}

}
