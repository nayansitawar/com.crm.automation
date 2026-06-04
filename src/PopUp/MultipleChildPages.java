package PopUp;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleChildPages {
	public static void main(String[] args) throws Exception {
		String youtube_url = "https://www.youtube.com/user/nopCommerce";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		String parentPage = driver.getWindowHandle();
		System.out.println(parentPage);
		
		List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
		for (WebElement web : links) {
			web.click();
			Thread.sleep(500);
		}
		Thread.sleep(1000);
		Set<String> children = driver.getWindowHandles();
		System.out.println(children);
		
		for (String str : children) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			if (actual_url.equals(youtube_url)) {
				break ;
			}
		}
		driver.findElement(By.name("search_query")).sendKeys("MrBeast");
	}
}
