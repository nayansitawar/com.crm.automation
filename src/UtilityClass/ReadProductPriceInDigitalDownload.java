package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ReadProductPriceInDigitalDownload extends Base{
	public static void main(String[] args) {
		preCondition();
		login();
		driver.findElement(By.xpath("//ul[@class='top-menu']/li[5]/a")).click();
		WebElement get1 = driver.findElement(By.xpath("//a[text()='3rd Album']/.. /.. /div[3]/div/span"));
		System.out.println(get1.getText());
		
		WebElement get2 = driver.findElement(By.xpath("//a[text()='Music 2']/.. /../div[3]/div/span"));
		System.out.println(get2.getText());
		WebElement get3 = driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/.. /../div[3]/div/span"));
		System.out.println(get3.getText());
		postCondition();
	}
}
