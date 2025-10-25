package practice_datadriventesting;

public class ReadRunTimeMavenParameterTest {

	public static void main(String[] args) {
	
		System.out.println("test ng test");

		String url = System.getProperty("url");
		String BROWSER = System.getProperty("browser");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		
		System.out.println("Env Data ==> URL ====>"+ url);
		System.out.println("Browser Data==> ====>" +BROWSER);
		
		
		
		
	}

}
