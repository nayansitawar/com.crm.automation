package Assignment_1;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformActionsOnAllChildBrowser {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String parent = driver.getWindowHandle();
		Actions act= new Actions(driver);
		List<WebElement> childBrowser = driver.findElements(By.xpath("//h3[text()='Follow us']/following-sibling::ul/li/a"));
		act.scrollToElement(driver.findElement(By.xpath("(//h3[text()='Follow us']/following-sibling::ul/li/a)[5]"))).perform();
		String rss_url = "https://demowebshop.tricentis.com/news/rss/1";
		String facebook_url="https://www.facebook.com/nopCommerce";
		String youtube_url = "https://www.youtube.com/user/nopCommerce";
		String google_url = "https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
		String twitter_url = "https://x.com/nopCommerce";
		for (WebElement web : childBrowser) {
			web.click();
			String current_url = driver.getCurrentUrl();
			if (current_url.equals(rss_url)) {
				driver.navigate().back();
			}
		}
		Set<String> allWindows = driver.getWindowHandles();
		for (String str : allWindows) {
			if (!str.equals(parent)) {
				driver.switchTo().window(str);
				String current_url = driver.getCurrentUrl();
				if (current_url.equals(facebook_url)) {
					driver.findElement(By.xpath("//input[contains(@id,'_r_')]")).sendKeys("414444464644");
					driver.findElement(By.xpath("(//input[contains(@id,'_r_')])[2]")).sendKeys("414444464644");	
					Thread.sleep(2000);
				}
				else if (current_url.equals(youtube_url)) {
					WebElement search = driver.findElement(By.xpath("//input[@name='search_query']"));
					search.sendKeys("vlogger bhai");
					Thread.sleep(1000);
					search.submit();
					Thread.sleep(2000);
				}
				else if (current_url.equals(google_url)) {
					WebElement googleHelp = driver.findElement(By.xpath("//a[text()='Google Help']"));
					act.scrollToElement(googleHelp);
					Thread.sleep(2000);
					googleHelp.click();
					Thread.sleep(2000);
				}
				else if (current_url.equals(twitter_url)) {
					driver.get("https://x.com/nopCommerce");
					driver.findElement(By.xpath("//a[contains(@class,'css-175oi2r r-sdzlij r-1phboty r-rs99b7 r-lrvibr r-eu3ka')]")).click();
					Thread.sleep(5000);
					driver.findElement(By.xpath("//input[@name='name']")).sendKeys("454566");
					Thread.sleep(2000);
					driver.findElement(By.xpath("//input[@name='email']")).sendKeys("1622");
					driver.findElement(By.xpath("//select[@id='SELECTOR_1']")).click();
					Thread.sleep(500);
					driver.findElement(By.xpath("//option[text()='July']")).click();
					
					driver.findElement(By.xpath("//select[@id='SELECTOR_2']")).click();
					Thread.sleep(500);
					driver.findElement(By.xpath("//option[text()='23']")).click();
					
					driver.findElement(By.xpath("//select[@id='SELECTOR_3']")).click();
					Thread.sleep(500);
					driver.findElement(By.xpath("//option[text()='2002']")).click();
					Thread.sleep(2000);
				}
			}
		}
		Thread.sleep(1000);
		driver.switchTo().window(parent);
		driver.close();
	}
}
