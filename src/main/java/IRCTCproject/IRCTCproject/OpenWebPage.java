package IRCTCproject.IRCTCproject;

import org.openqa.selenium.WebDriver;

public class OpenWebPage {
	
	private WebDriver driver;
	
	//constructor
	public OpenWebPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//
	
	
	
	//actions
	public void openWebPage(String url) throws InterruptedException {
		driver.get(url);
        driver.manage().window().maximize();
        Thread.sleep(6000);
	}
	

}
