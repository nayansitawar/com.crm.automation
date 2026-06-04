package ScreenShot;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenShot {
	public static void main(String[] args) throws Exception {
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":", "-");
		String fileName="dwsIcon"+dynamic;
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement demoIcon = driver.findElement(By.xpath("//div[@class='header-logo']"));
		File from = demoIcon.getScreenshotAs(OutputType.FILE);
	    File to= new File("./ScreenShot/"+fileName+".png");
	    FileHandler.copy(from, to);
	    driver.close();
	}
}
