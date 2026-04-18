package gridSample;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleGrid {

	@Test
	public void googleTest() throws MalformedURLException, URISyntaxException, InterruptedException {

		//		ChromeOptions options = new ChromeOptions();
		//		options.setPlatformName("Windows 11");


		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setBrowserName("chrome");

		WebDriver driver = new RemoteWebDriver( new URI ("http://192.168.100.34:4444").toURL(), caps);
		


		driver.get("https://google.com");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);

		driver.quit();

		/* To achive the parallel Selenium Grid April 2026:
		 * 
		 * Step 1: 
		 * Create Hub on Client(localMachine)
		 * Use this syntax "java -jar selenium-server-4.41.0.jar hub" on CLI Command
		 * 
		 * then check the UI using the http://192.168.100.34:4444/ on the browser
		 * 
		 * Note: the UI Browser is depend on the server give IP Address.
		 * 
		 * Step 2:
		 * To achieve to add an specific node or browser to use, the user must create .toml file external on the local
		 * to define what browser need to use for the specific machine. So for this class this will be the Machine A (Chrome Browser)
		 * 
		 * Add this in toml file:
		 * [node]
           max-sessions = 10

           [[node.driver-configuration]]
           display-name = "ChromeNode"
           stereotype = '{"browserName": "chrome"}'
		 * 
		 * Step 3:
		 * use this syntax in CLI Commands
		 * 
		 * java -jar selenium-server-4.41.0.jar node --hub http://192.168.100.34:4444 --detect-drivers false --config chrome-node.toml
		 * 
		 * then check on the UI of the selenium Grid if the desired Chrome node will be added
		 * 
		 * Then you can run the xml of this project to check if the parallel execution with selenium grid.
		 * 
		 * The Setup of the Machine B(Edge Node) will be on the EdgeGrid.java class
		 * 
		 * */


	}

}
