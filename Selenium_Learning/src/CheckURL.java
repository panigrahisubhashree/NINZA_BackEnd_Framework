import org.openqa.selenium.chrome.ChromeDriver;

public class CheckURL {

	public static void main(String[] args) {
	
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.actitime.com/");
		
		String currenturl = driver.getCurrentUrl();
		System.out.println(currenturl);
		
		System.out.println(currenturl.contains("act"));
	}

}
