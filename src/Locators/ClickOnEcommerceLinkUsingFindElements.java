package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnEcommerceLinkUsingFindElements {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		List<WebElement> click = driver.findElements(By.xpath("//h3[text()='Follow us']/../ul/li/a"));
	//	System.out.println(click.size());
		for (WebElement web : click) {
			web.click();
			String actual_url=driver.getCurrentUrl();
			if (actual_url.contains("https://demowebshop.tricentis.com/news/rss/1")) {
				driver.navigate().back();
			}
		}
	}
}