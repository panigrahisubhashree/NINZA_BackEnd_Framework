package takesscreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToTakeScreenshotphotoOfWebElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.udemy.com/");
		Thread.sleep(3000);
		
		File Temp =driver.findElement(By.xpath("//img[@alt='Udemy'and @loading='lazy']")).getScreenshotAs(OutputType.FILE);
		
		File src = new File("./errorshot/udemyLogo.jpeg");
		
		FileHandler.copy(Temp, src);
		

	}

}

	