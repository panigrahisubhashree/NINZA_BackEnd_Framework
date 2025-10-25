package webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToExploreManageMethod {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://chatgpt.com/");
		
		///To Maximize the window
		
		//driver.manage().window().maximize();
		
		//Thread.sleep(3000);
		
		/// To minimize the window
		
		//driver.manage().window().minimize();
		
		/// To make Fullscreen // It will hide Url bar and close button
		
		//driver.manage().window().fullscreen();
		
		///To get size of the window
		
		//Dimension sizeofthebrowser = driver.manage().window().getSize();
		
		//System.out.println(sizeofthebrowser);
		
		//System.out.println(sizeofthebrowser.getHeight());
		
		//System.out.println(sizeofthebrowser.getWidth());
		
		///To set size 
		
	    //Dimension d = new Dimension(500,300);
	    
	    
	    //driver.manage().window().setSize(d);
	    
	    ///or
	    
	    //driver.manage().window().setSize(new Dimension(500,300));
		
		///To get position of Browser
		
		Point positionofthebrowser = driver.manage().window().getPosition();
		
		System.out.println(positionofthebrowser);
		
		System.out.println(positionofthebrowser.getX());
		
		System.out.println(positionofthebrowser.getY());
	    
		/// To set position
		
		//Point p = new Point(150,150);
		
		//driver.manage().window().setPosition(p);
		
		///or
		
		//driver.manage().window().setPosition(new Point(200,200));
		
		
		
	    
	    
	    
	    
		
		
		
		
		
		

	}

}
