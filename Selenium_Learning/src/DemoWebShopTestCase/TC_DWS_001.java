package DemoWebShopTestCase;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import advance_selenium_A3.BaseClass;

public class TC_DWS_001 extends BaseClass {
	
	@Test
	public void toCheckBookPage() {
		String ExpectedData = "Books";
		driver.findElement(By.partialLinkText("Books")).click();
		String ActualData = driver.findElement(By.xpath("//h1[text()='Books']")).getText();
		
		//Hard Assert
		Assert.assertEquals(ActualData, ExpectedData);
		Reporter.log("successfully navigated to books page",true);
		
		//Soft Assert
		/*SoftAssert sa = new SoftAssert();
		sa.assertEquals(ActualData, ExpectedData);
		sa.assertAll();*/     //to get error line because soft assert will not stop execution if any error present in validation
	}

}
