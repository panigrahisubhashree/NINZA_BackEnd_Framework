package zomato_homework;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToNavigateWebpageOfZomato {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.zomato.com/"); //To navigate to zomato webpage
		
		String tocapturetitle = driver.getTitle(); // To capture Title of the zomato webpage
		
		System.out.println(tocapturetitle); // To print the Title
		
		String tocaptureurl = driver.getCurrentUrl();
		
		System.out.println(tocaptureurl);
	}

}
