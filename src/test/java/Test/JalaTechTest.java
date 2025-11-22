package Test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Base.Browser;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.employeeDetailsPage;
import Untils.Unility;

public class JalaTechTest extends Browser {
     WebDriver driver;
	LoginPage loginPage;
	HomePage homepage;
	employeeDetailsPage employeeDetailsPage;
	
	@BeforeTest
	public void launchBrowser() {
        driver = launchChrome();  
		
	}
	
	@BeforeClass
	private void createObject() {
		loginPage= new LoginPage(driver);
		employeeDetailsPage = new employeeDetailsPage(driver);
		homepage=new HomePage(driver);


	}
	
	@BeforeMethod
	public void launchURL() {
		driver.get("https://magnus.jalatechnologies.com");
	}
	
	@Test
	public void verifyLoginPage() throws InterruptedException {
		String logInPageTitle = driver.getTitle();
		System.out.println(logInPageTitle);
		
		loginPage.clickAndEnterEmail("training@jalaacademy.com");
		loginPage.clickAndEnterPassword("jobprogram");
		loginPage.clickOnSignInButton();
		String loggedInPageTitle = driver.getTitle();
		System.out.println(loggedInPageTitle);
		Thread.sleep(500);
		homepage.clickAndVerifyLableEmployee();
		Thread.sleep(500);
		homepage.VerifySubOptionsOfEmployeeLable();
		Thread.sleep(500);
		homepage.clickAndVerifyLableCreate();
		Thread.sleep(500);
		employeeDetailsPage.verifyEmployee_detailsHeader();
		Thread.sleep(500);
		employeeDetailsPage.clickAndEnterfirstName("Sachin");
		Thread.sleep(500);
		employeeDetailsPage.clickAndEnterlastName("Nikam");
		Thread.sleep(500);
		employeeDetailsPage.clickAndEnteremail("nikamsachin@gmail.com");
		Thread.sleep(500);
		employeeDetailsPage.clickAndEntermobileNumber("9876765665");
		Thread.sleep(500);
		employeeDetailsPage.clickAndEnterdob("29/11/1998");
		Thread.sleep(500);
		employeeDetailsPage.clickRadioButtonMale();
		Thread.sleep(500);
        employeeDetailsPage.clickAndEnterAdress("sai baba colony dabhadi");
        Thread.sleep(500);
        employeeDetailsPage.clickAndSelectCountry("India");
        Thread.sleep(500);
//        employeeDetailsPage.selectCityFromDropdown("pune");
//        Thread.sleep(500);
       
        employeeDetailsPage.clickotherCityCheckbox();
        Thread.sleep(500);
        employeeDetailsPage.clickAndEntercityName("Nashik");
        Thread.sleep(500);
       employeeDetailsPage.clickCheckboxAWS();
       Thread.sleep(500);
      
        employeeDetailsPage.clickSaveButton();
        Thread.sleep(500);
        employeeDetailsPage.clickhomebtn();
        Thread.sleep(500);
//        homepage.clickAndVerifyLableSearch();
//		Thread.sleep(500);
		homepage.clickAndVerifyLablemore();
		Thread.sleep(500);
		homepage.clickAndVerifyLablemultipletabs();
		Thread.sleep(500);
		homepage.clickAndVerifyLabelmenu();
		Thread.sleep(500);
		homepage.clickAndVerifyLabelTesting();
		Thread.sleep(500);
		homepage.clickAndVerifylabelJava();
		Thread.sleep(500);
		homepage.clickAndVerifylabelNet();
		Thread.sleep(500);
		homepage.clickAndVerifylabelDatabase();
		Thread.sleep(500);
		homepage.clickAndVerifylabelSubmenu();
		Thread.sleep(500);
	

		
		homepage.clickAndVerifylabelSelenium();
		Thread.sleep(500);
		homepage.clickAndVerifylabelAutocomplete();
		Thread.sleep(500);
		homepage.clickAndVerifylabelCollapsible();
		Thread.sleep(500);
		homepage.clickAndVerifylabelImage();
		Thread.sleep(500);
	
		homepage.uploadImage("D:\\Tc\\istockphoto-1317323736-612x612.jpg", "Sachin");
		Thread.sleep(500);
		
		homepage.clickAndVerifyuploadBtn();
		Thread.sleep(500);


		homepage.clickAndVerifylabelSlider();  // Slider page open
		Thread.sleep(1000);  // slider load properly
         // Move slider RIGHT
		    homepage.moveSliderRight();
		    Thread.sleep(500);

		    // Move slider LEFT
		    homepage.moveSliderLeft();
		    Thread.sleep(500);
		
	homepage.clickAndVerifylogoutButton();


		
		
		
		
	}
	
	@AfterMethod
	private void logout(ITestResult result) throws IOException {
		if(ITestResult.FAILURE==result.getStatus()) {
			Unility.captureScreenShot(driver);
			
		}
		System.out.println("aftermethod");
		
		
		

	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	
	

}

		
		
		