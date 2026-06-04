package PopUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalendarWithoutTextField {
	public static void main(String[] args) throws Exception {
		//logic for current and after date
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate dateAfter= date.plusDays(120);
		
		//create format
		DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String todayDate = date.format(formatter);
		System.out.println(todayDate);
		String afterDate = dateAfter.format(formatter);
		
		//script
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver= new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[contains(@id,'"+todayDate+"')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(1000);
		for(;;) {
			List<WebElement> found = driver.findElements(By.xpath("//li[contains(@id,'"+afterDate+"')]"));
			Thread.sleep(1000);
			if (found.isEmpty()) {
				driver.findElement(By.id("img2Nex")).click();
			}
			else {
				found.get(0).click();
				break;
			}
		}
		Thread.sleep(1000);
		driver.close();
	}
}
/* here task is to make script dynamic , click on the current date 
 * and date after 120 days ,whenever you are performing script should
 * click on current date and 120 days after date
 */
