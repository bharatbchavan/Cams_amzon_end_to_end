package Utilities_pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Lister_logic implements ITestListener{
public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		
		
		//taking screenshot in selenium
		TakesScreenshot ts= (TakesScreenshot)driver;
		File f1=ts.getScreenshotAs(OutputType.FILE);
		
		File f2= new File("C:\\AUTOMATION CLASS-MANISH-SIR-ALL-SOFTWARE\\Cams_project\\Screenshot\\passtc\\passtestedtc"+Math.random()+".png");
		
		try {
			FileHandler.copy(f1, f2);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		//taking screenshot in selenium
				TakesScreenshot ts= (TakesScreenshot)driver;
				File f1=ts.getScreenshotAs(OutputType.FILE);
				
				File f2= new File("C:\\AUTOMATION CLASS-MANISH-SIR-ALL-SOFTWARE\\Cams_project\\Screenshot\\fialtc\\failedtc"+Math.random()+".png");
				
				try {
					FileHandler.copy(f1, f2);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}
	
	
		
	
		
	}


