package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPage {
	public static void main(String[] args) throws Exception {
	    WebDriver driver= new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("https://demowebshop.tricentis.com/");
	    TakesScreenshot ts= (TakesScreenshot) driver;
	    File from = ts.getScreenshotAs(OutputType.FILE);
	    File to = new File("C:\\M8\\com.crm.seleniumM8\\ScreenShot\\demoHomePage.png");
	    FileHandler.copy(from, to);
	    
//	    ChromeDriver driver= new ChromeDriver();
//	    driver.manage().window().maximize();
//	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	    driver.get("https://demowebshop.tricentis.com/");
//	    File from = driver.getScreenshotAs(OutputType.FILE);
//	    File to = new File("C:\\M8\\com.crm.seleniumM8\\ScreenShot\\demoHomePage.png");
//	    FileHandler.copy(from, to);
	}
}
