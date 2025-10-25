package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cricbuzz {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Rankings')]//parent::div[@id='rankingDropDown']")).click();
		driver.findElement(By.xpath("//a[contains(text(),'ODI')]")).click();
		WebElement player = driver.findElement(By.xpath("//a[contains(text(),'Virat Kohli')]"));
		String ranking = "//a[contains(text(),'"+player+"')]//parent::div//following::div[@class='cb-col cb-col-17 cb-rank-tbl pull-right']";
		WebElement ratingElement = driver.findElement(By.xpath(ranking));
        String rating = ratingElement.getText();

        System.out.println("Rating of " + player + " is: "  + rating);

	}

}
