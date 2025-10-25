package Mock;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task5 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.giallozafferano.com/");
		
		driver.navigate().back();
		driver.get("https://www.giallozafferano.com/");
		driver.navigate().refresh();
		driver.quit();

	}

}
