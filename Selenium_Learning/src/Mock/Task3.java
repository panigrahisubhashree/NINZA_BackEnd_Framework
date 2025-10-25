package Mock;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.zomato.com/bangalore/olive-garden-sanjay-nagar-bangalore");
		Dimension storesize = driver.manage().window().getSize();
		System.out.println(storesize);
		System.out.println(storesize.getHeight());
		System.out.println(storesize.getWidth());
		driver.close();
		
	}

}
