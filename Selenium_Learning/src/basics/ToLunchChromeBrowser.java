package basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToLunchChromeBrowser {

	public static void main(String[] args) {
		// Launch Chrome browser
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://chatgpt.com/");// navigate to the chatgpt application 
		
		driver.get("https://www.kaggle.com/datasets");
	}

}
