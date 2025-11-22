 package Pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class employeeDetailsPage  {
	private WebDriver driver;
	
	@FindBy(xpath="//h1")
	private WebElement headerEmployee_details;
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	private WebElement firstNameTextbox;
	
	@FindBy(xpath="//input[@placeholder='Last Name']")
	private WebElement lastNameTextbox;
	
	@FindBy(xpath="//input[@placeholder='Email Id']")
	private WebElement emailTextbox;
	
	@FindBy(xpath="//input[@id='MobileNo']")
	private WebElement mobileNumberTextbox;
	
	@FindBy(xpath="//input[@id='DOB']")
	private WebElement dobTextbox;
	
	@FindBy(xpath="//input[@id='rdbMale']")
	private WebElement maleRadioButton;
	
	@FindBy(xpath="//*[@id='Address']")
	private WebElement inputAdress;
	
	@FindBy(xpath="//*[@id='CountryId']")
	private WebElement countryDropdown;
	
	@FindBy(xpath="//*[text()='India']")
	private WebElement optionIndia;
	
	@FindBy(xpath="//*[@id='CityId']")
	private WebElement cityDropdown;
	
	@FindBy(xpath="//*[text()='Pune']")
	private WebElement optionPune;
	
	@FindBy(xpath="//span[@class='checkmark']")
	private WebElement otherCityCheckbox;
	
	@FindBy(xpath="//input[@id='OtherCity']")
	private WebElement cityNameTextbox;
	
	@FindBy(xpath="//input[@name='chkSkill_5']")
	private WebElement skillCheckbox;
	
	@FindBy(xpath="//*[@class= 'btn btn-success m-r-xs']")
	private WebElement saveButton;
	
	@FindBy(xpath="(//*[@class= 'fa fa-dashboard'])[2]")
	private WebElement homebtn;
	
	
	
	
	
	public employeeDetailsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void verifyEmployee_detailsHeader() throws InterruptedException {
		Thread.sleep(1000);
		String Header = headerEmployee_details.getText();
        System.out.println("Hedaer text = "+ Header );

	}
	
	public void clickAndEnterfirstName(String firstname) throws InterruptedException {
		Thread.sleep(300);
		firstNameTextbox.click();
		Thread.sleep(300);
		firstNameTextbox.clear();
		Thread.sleep(300);
		firstNameTextbox.sendKeys(firstname);
		Thread.sleep(500);
		
	}
	

  public void clickAndEnterlastName(String lastname) throws InterruptedException {
	Thread.sleep(300);
	lastNameTextbox.click();
	Thread.sleep(300);
	lastNameTextbox.clear();
	Thread.sleep(300);
	lastNameTextbox.sendKeys(lastname);
	Thread.sleep(300);
	
  }

public void clickAndEnteremail(String email) throws InterruptedException {
	Thread.sleep(300);
	emailTextbox.click();
	Thread.sleep(300);
	emailTextbox.clear();
	Thread.sleep(500);
	emailTextbox.sendKeys(email);
	Thread.sleep(500);
	
}

public void clickAndEntermobileNumber(String number) throws InterruptedException {
	Thread.sleep(500);
	mobileNumberTextbox.click();
	Thread.sleep(500);
	mobileNumberTextbox.clear();
	Thread.sleep(500);
	mobileNumberTextbox.sendKeys(number);
	Thread.sleep(500);
}

public void clickAndEnterdob(String dob) throws InterruptedException {
	Thread.sleep(500);
	dobTextbox.click();
	Thread.sleep(500);
	dobTextbox.clear();
	Thread.sleep(500);
	dobTextbox.sendKeys(dob);
	Thread.sleep(500);
}

public void clickRadioButtonMale() throws InterruptedException {
	Thread.sleep(500);
	maleRadioButton.click();
	Thread.sleep(500);
	}


public void clickAndEnterAdress(String adress) throws InterruptedException {
	Thread.sleep(500);
	inputAdress.click();
	Thread.sleep(500);
	inputAdress.clear();
	Thread.sleep(500);
	inputAdress.sendKeys(adress);
	Thread.sleep(500);
}
	
	public void clickAndSelectCountry(String countryName ) throws InterruptedException {
		Thread.sleep(1000);
        Select select = new Select(countryDropdown);
        select.selectByVisibleText(countryName); 
        Thread.sleep(500);

	}
	
//	public void selectCityFromDropdown(String cityName) {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait.until(ExpectedConditions.elementToBeClickable(cityDropdown));
//	    
//	    Select select = new Select(cityDropdown);
//	    select.selectByVisibleText(cityName);
//	    System.out.println("City selected: " + cityName);
//	    
//	}
	
	public void clickotherCityCheckbox() throws InterruptedException {
	    Actions actions = new Actions(driver);
	    actions.scrollToElement(otherCityCheckbox).build().perform();
	    otherCityCheckbox.click();
	    Thread.sleep(500);
	}
	public void clickAndEntercityName(String cityName) throws InterruptedException {
		Thread.sleep(300);
		cityNameTextbox.click();
		Thread.sleep(300);
		cityNameTextbox.clear();
		Thread.sleep(300);
		cityNameTextbox.sendKeys(cityName);
		Thread.sleep(500);
		
	}
	
	



	public void clickCheckboxAWS() throws InterruptedException {
	    Actions actions = new Actions(driver);
	    actions.scrollToElement(skillCheckbox).build().perform();
	    skillCheckbox.click();
	    Thread.sleep(500);
	}
	
	public void clickSaveButton() throws InterruptedException {
		Thread.sleep(500);
		saveButton.click();
		Thread.sleep(1000);

	}
	
	public void clickhomebtn() throws InterruptedException {
		Thread.sleep(500);
		homebtn.click();
		Thread.sleep(1000);
	}
	
	
	public void acceptAlert(WebDriver driver) {
	    try {
	        // Wait for the alert to be present
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.alertIsPresent());

	        // Switch to the alert and accept it
	        Alert alert = driver.switchTo().alert();
	        System.out.println("Alert text: " + alert.getText());
	        alert.accept();
	    } catch (NoAlertPresentException e) {
	        System.out.println("No alert present to accept.");
	    }
	}
	
	

}
