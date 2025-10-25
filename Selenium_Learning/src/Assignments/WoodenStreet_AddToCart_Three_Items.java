package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WoodenStreet_AddToCart_Three_Items {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(
				"https://www.woodenstreet.com/?utm_source=Google&utm_medium=cpc&utm_campaign=14220867988&cid=Cj0KCQjwoZbBBhDCARIsAOqMEZUumKDu48mMD3LMcIknoql490hYFe12OFNpy1RDplaWqss-TkR4phsaAohuEALw_wcB&pl=&kw=wooden%20street&utm_adgroup=125331114403&gad_source=1&gad_campaignid=14220867988&gbraid=0AAAAAC-R-9unizPAPvk3pTVTP8IMsPOOR&gclid=Cj0KCQjwoZbBBhDCARIsAOqMEZUumKDu48mMD3LMcIknoql490hYFe12OFNpy1RDplaWqss-TkR4phsaAohuEALw_wcB");

		for (;;) {
			try {
				WebElement close = driver.findElement(By.xpath("//img[@alt='modal-close-img']"));
				close.click();
				break;
			} catch (Exception e) {
				Thread.sleep(3000);
			}
		}

		WebElement sofa = driver.findElement(By.xpath("//p[text()='Sofas']"));

		Actions action = new Actions(driver);
		action.moveToElement(sofa).perform();

		driver.findElement(By.xpath("//p[text()='Sofas']/../..//span[text()='Fabric Sofas']")).click();

		driver.findElement(By.xpath("//h3[text()='Henry 3 Seater Sofa (Velvet, Chestnut Brown)']")).click();

		

		driver.findElement(By.xpath("//button[@class='style_buyNow__1GogT undefined']")).click();

	

		driver.findElement(By.xpath("//button[text()='Back To product Information']")).click();
        Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@alt='Home Furniture Online']")).click();

		WebElement bedroom = driver.findElement(By.xpath("//p[text()='Bedroom']"));
		Actions action1 = new Actions(driver);
		action1.moveToElement(bedroom).perform();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//span[text()='King Size Beds']")).click();

		driver.findElement( 
				By.xpath("//h3[text()='Clemency Bed with Box Storage (King Size, Columbian Walnut Finish)']")).click();

		WebElement quantity = driver.findElement(By.xpath("//span[text()='Quantity']"));
		action1.moveToElement(quantity).perform();
		driver.findElement(By.xpath("(//button[@id='button-cart-buy-now'])[2]")).click();

		driver.findElement(By.xpath("//button[text()='Back To product Information']")).click();

		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@alt='Home Furniture Online']")).click();
		
		
		WebElement Office = driver.findElement(By.xpath("//p[text()='Study & Office']"));
		action1.moveToElement(Office).perform();
		driver.findElement(By.xpath("//p[text()='Study & Office']/../..//span[text()='Laptop Tables']")).click();
		
		driver.findElement(By.xpath("//h3[text()='Bristol Motorized Height Adjustable Electric Study Table (White Finish)']")).click();
		
		WebElement quan = driver.findElement(By.xpath("//span[text()='Quantity']"));
		action1.moveToElement(quan).perform();
		
		driver.findElement(By.xpath("(//button[@id='button-cart-buy-now'])[2]")).click();
		
		driver.findElement(By.xpath("//button[text()='Back To product Information']")).click();

		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@alt='Home Furniture Online']")).click();

	
	}

}
