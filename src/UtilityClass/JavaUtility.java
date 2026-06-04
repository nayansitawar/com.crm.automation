package UtilityClass;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class JavaUtility {
	public static String dynamicNameWithDateAndTime(String str) {
		return str+LocalDateTime.now().toString().replaceAll(":", "-");
	}
	
	public static void takeWebPageScreenShot(WebDriver driver, String path) throws Exception {
		TakesScreenshot ts= (TakesScreenshot) driver;
	    File from = ts.getScreenshotAs(OutputType.FILE);
	    File to = new File(path);
	    FileHandler.copy(from, to);
	}
}
