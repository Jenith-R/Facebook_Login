package hookClass;

import baseClass.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends Base{

	
	@Before
	public static void beforeExecution() {
	
		launchBrowser();
		getUrl("https://facebook.com/");

	}
	
	@After
	public static void afterExecution() {
	
		System.out.println("User Logged IN");
		
	}

	
	
}
