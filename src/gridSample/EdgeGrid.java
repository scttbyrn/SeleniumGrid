package gridSample;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class EdgeGrid {

	@Test
	public void googleTest() throws MalformedURLException, URISyntaxException, InterruptedException {

		//		EdgeOptions options = new EdgeOptions();
		//		options.setPlatformName("Windows 11");


		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setBrowserName("MicrosoftEdge");


		WebDriver driver = new RemoteWebDriver( new URI ("http://192.168.100.34:4444").toURL(), caps);


		driver.get("https://github.com");
		driver.manage().window().maximize();

		Thread.sleep(5000);

		
		driver.quit();



		/* This will be the Machine B class (Edge Browser)
		 * 
		 * Step 1:
		 * Upload java.jre on the local machine of the Machine B
		 * 
		 * then create .toml file to set edge browser with the selenium grid
		 * 
		 * and input this syntax:
		 * 
		 * [node]
           max-sessions = 10

           [[node.driver-configuration]]
           display-name = "EdgeNode"
           stereotype = '{"browserName": "MicrosoftEdge"}'


		 * Step 2:
		 * connect this Machine B on CLI Command
		 * 
		 * then use this syntax :
		 * java -jar selenium-server-4.41.0.jar node --hub http://192.168.100.34:4444 --detect-drivers false --config edge-node.toml --publish-events tcp://192.168.100.34:4442 --subscribe-events tcp://192.168.100.34:4443 
		 * 
		 * the command above will automatically added new server and publish it on the hub with the specific browser(edge node).
		 * 
		 * then check on the UI of the selenium grid to verify if new server added.
		 * 
		 * then run this freely on xml files 
		 * 
		 * and this will work parallel with Machine A (Chrome) and Machince B (Edge) at the same time.
		 * 
		 * 
		 * 
		 * */


	}

}
