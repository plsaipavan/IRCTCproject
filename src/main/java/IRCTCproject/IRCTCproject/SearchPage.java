package IRCTCproject.IRCTCproject;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private TakesScreenshot shot;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor) driver;
		this.shot = (TakesScreenshot) driver;
	}
	
	//locators
	private By fromXpath = By.xpath("//input[@aria-label='Enter From station. Input is Mandatory.']");
	private By fromOptionsXpath = By.xpath("//ul[@role = 'listbox']//li[@role = 'option']");
	
	private By toXpath = By.xpath("//input[@aria-label='Enter To station. Input is Mandatory.']");
	private By toOptionsXpath = By.xpath("//ul[@role = 'listbox']//li[@role = 'option']");
	
	private By dateXpath = By.xpath("//input[@class='ng-tns-c69-9 ui-inputtext ui-widget ui-state-default ui-corner-all ng-star-inserted']");
	
	private By classDropdownXpath = By.xpath("(//span[@class='ui-dropdown-trigger-icon ui-clickable ng-tns-c76-10 pi pi-chevron-down'])[1]");
	
	private By classOptionsXpath = By.xpath("//li[@role = 'option']");
	
	private By checkBoxXpath = By.xpath("//label[normalize-space()='Person With Disability Concession']");
	
	private By okXpath = By.xpath("//span[@class='ui-button-icon-left ui-clickable pi pi-check']");
	
	private By searchTrainsXpath = By.xpath("//button[normalize-space()='Search Trains']");
	
	private By chzButtonXpath = By.xpath("//table[@class='ng-tns-c89-35']//label[@for='CHZ'][normalize-space()='CHARLAPALLI']");
			
	private By trainsXpath = By.xpath("//div[contains(@class, 'train-heading')]");
	
	
	//actions
	public void enterFromStation(String source) throws InterruptedException {
		WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(fromXpath));
		from.sendKeys(source);
		Thread.sleep(700);
		List<WebElement> fromOptions = driver.findElements(fromOptionsXpath);
		
		for(WebElement option : fromOptions) {
        	if(option.getText().contains("HYDERABAD")) {
        		js.executeScript("arguments[0].click()", option);
        		break;
        	}
        }
		Thread.sleep(1000);
	}
	
	public void enterToStation(String destination) throws InterruptedException {
		WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(toXpath));
		to.sendKeys(destination);
		Thread.sleep(700);
		List<WebElement> toOptions = driver.findElements(toOptionsXpath);
		for(WebElement option : toOptions) {
        	if(option.getText().contains("JN")) {
        		js.executeScript("arguments[0].click()", option);
        		break;
        	}
        	System.out.println(option.getText());
        }
		Thread.sleep(1000);
	}
	
	public void searchTrains() throws InterruptedException {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(4);
        
        String todayFormat = formatter.format(today);
        String futureDateFormat = formatter.format(futureDate);
        
        System.out.println(todayFormat);
        System.out.println(futureDateFormat);
        
        WebElement date = driver.findElement(dateXpath);
        js.executeScript("arguments[0].value = '';", date);
        date.sendKeys(futureDateFormat);
        
        WebElement classDropdown = driver.findElement(classDropdownXpath);
        classDropdown.click();
        Thread.sleep(1000);
        
        List<WebElement> classOptions = driver.findElements(classOptionsXpath);
        
        for(WebElement option : classOptions) {
        	if(option.getText().contains("Sleeper")) {
        		option.click();
        	}
        }
        Thread.sleep(1000);
        
        WebElement checkBox = driver.findElement(checkBoxXpath);
        checkBox.click();
        Thread.sleep(1000);
        
        
        WebElement ok = driver.findElement(okXpath);
        ok.click();
        Thread.sleep(1000);
        
        
        WebElement searchTrains = driver.findElement(searchTrainsXpath);
        searchTrains.click(); 
	}
	
	public void printAvailableTrains() throws InterruptedException {
		WebElement chzButton = wait.until(ExpectedConditions.visibilityOfElementLocated(chzButtonXpath));
        chzButton.click();
        
        js.executeScript("window.scrollBy(0, 200)");
        
        List<WebElement> trains = driver.findElements(trainsXpath);
        
        for(WebElement train : trains) {
        	System.out.println(train.getText());
        }
        Thread.sleep(2000);
	}
	
	public void takeScreenShot() throws InterruptedException {
        File sourceFile = shot.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir") + "\\screenshots\\image.png");
       
        sourceFile.renameTo(targetFile);
        Thread.sleep(2000);
	}
	
}
