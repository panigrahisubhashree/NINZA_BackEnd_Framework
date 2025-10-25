package Mock;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.barbequenation.com/");
		String storesessionid = driver.getWindowHandle();
		System.out.println(storesessionid);
		String storecurrenturl = driver.getCurrentUrl();
		System.out.println(storecurrenturl);
		
		Point storeposition = driver.manage().window().getPosition();
		System.out.println(storeposition);
		driver.quit();
	}

}
