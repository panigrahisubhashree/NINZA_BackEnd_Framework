package Mock;

import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
		
     ChromeDriver driver = new ChromeDriver();
     driver.get("https://in.kalkifashion.com/");
     
     String storetitle = driver.getTitle();
     
     System.out.println(storetitle);
     
     driver.close();
     

	}

}
