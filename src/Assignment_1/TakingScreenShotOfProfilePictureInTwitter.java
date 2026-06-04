package Assignment_1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakingScreenShotOfProfilePictureInTwitter {
	public static void main(String[] args) throws Exception {
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":", "-");
		String fileName="twitter"+dynamic;
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://x.com/KKMenon_");
		WebElement pp = driver.findElement(By.cssSelector(".css-175oi2r.r-12181gd.r-1pi2tsx.r-13qz1uu.r-o7ynqc.r-6416eg.r-1ny4l3l"));
		File from = pp.getScreenshotAs(OutputType.FILE);
	    File to= new File("./ScreenShot/"+fileName+".png");
	    FileHandler.copy(from, to);
	    driver.close();
	}
}
