package UtilityClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowser {
	public static void main(String[] args) {
		String browser= "edge";
		if (browser.equals("chrome")) {
			ChromeDriver driver= new ChromeDriver();
		}
		else if (browser.equals("firefox")) {
			FirefoxDriver driver= new FirefoxDriver();
		}
		else if (browser.equals("edge")) {
			EdgeDriver driver= new EdgeDriver();
		}
		else {
			ChromeDriver driver= new ChromeDriver();
		}
	}
}
