package webdriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureTitle {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.kaggle.com/datasets");//navigate to kaggle application
		
		//String titleOfWebpage = driver.getTitle();//get title of the application and store in variable  
		//System.out.println(titleOfWebpage); //title will be print 
		
		String storetitle = driver.getTitle();
		
		System.out.println(storetitle);

	}

}
