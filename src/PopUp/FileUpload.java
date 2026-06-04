package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		Thread.sleep(1000);
		WebElement uploadElement=driver.findElement(By.xpath("//input[@type='file']"));
		Thread.sleep(1000);
		//use path of the file that you want to upload
		uploadElement.sendKeys("C:\\Users\\nayan\\OneDrive\\Desktop\\Excel.edited1.docx");
	}
}
