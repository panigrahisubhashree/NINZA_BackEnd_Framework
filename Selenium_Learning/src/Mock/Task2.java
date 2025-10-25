package Mock;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.eatcaliforniaburrito.com/");

		String storecurrenturl = driver.getCurrentUrl();
		System.out.println(storecurrenturl);
		driver.close();
	}

}
