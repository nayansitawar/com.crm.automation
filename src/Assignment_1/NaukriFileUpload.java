package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriFileUpload {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.id("register_Layer")).click();
		driver.findElement(By.cssSelector(".formInput.mandatory.__input")).sendKeys("nayan sitawar");
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("nayansisscnsic@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456789");
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("9999999999");
		driver.findElement(By.xpath("//div[@role='radio']")).click();
		Thread.sleep(1000);
		WebElement resumeUpload = driver.findElement(By.xpath("//input[@type='file']"));
		resumeUpload.sendKeys("C:\\Users\\nayan\\OneDrive\\Desktop\\nayan\\nayan sitawar resume.pdf");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()='Register now']")).click();
		driver.quit();
	}
}
