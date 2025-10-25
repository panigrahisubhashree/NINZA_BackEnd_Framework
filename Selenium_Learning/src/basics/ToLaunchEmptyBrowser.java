package basics;


import org.openqa.selenium.edge.EdgeDriver;

public class ToLaunchEmptyBrowser {

	public static void main(String[] args) {
	
		//Launch edge browser
		
		EdgeDriver driver = new EdgeDriver();
		
		driver.get("https://www.flipkart.com/");
		
	
	}

}
