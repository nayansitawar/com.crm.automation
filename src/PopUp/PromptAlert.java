package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptAlert {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
		driver.findElement(By.cssSelector(".btn.btn-info")).click();
		Alert alert= driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.sendKeys("helleooeoeookodehiound");
		Thread.sleep(1000);
		alert.accept();
		Thread.sleep(1000);
		driver.quit();
	}
}
