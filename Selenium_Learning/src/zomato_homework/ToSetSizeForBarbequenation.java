package zomato_homework;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToSetSizeForBarbequenation {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
        Dimension d = new Dimension(600,600);
	    
	    driver.manage().window().setSize(d);
	}

}
