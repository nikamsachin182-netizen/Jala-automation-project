package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;  // keep driver reference
	@FindBy(xpath="(//*[contains(@class,'fa fa-users')]//following::i)[1]")
	private WebElement labelEmployee;
	
	@FindBy(xpath="//*[contains(@href,'/Employee/Create')]")
	private WebElement labelCreate;
	
	
	
	@FindBy(xpath="//*[contains(@href,'/Employee/Search')]")
	private WebElement labelSearch;
	
	@FindBy(xpath="(//*[contains(@class,'fa fa-th-list')]//following::i)[1]")
	private WebElement labelMore;
	
	@FindBy(xpath="//a[@href='/Home/Tabs']")
	private WebElement labelMultipletabs;
	
	@FindBy(xpath="//a[@href='/Home/Menu']")
	private WebElement labelMenu;
	
	@FindBy(xpath="//a[@href='/Home/AutoComplete']")
	private WebElement labelAutocomplete;
	
	@FindBy(xpath="//a[@href='/Home/Collapse']")
	private WebElement labelCollapsible;
	
	@FindBy(xpath="//a[@href='/Home/UploadImage']")
	private WebElement labelImage;
	
	@FindBy(xpath="//a[@href='/Home/Slider']")
	private WebElement labelSlider;
	
	@FindBy(xpath="//a[@href='/Home/Tooltip']")
	private WebElement labelTooltip;
	
	@FindBy(xpath="//a[@href='/Home/Popup']")
	private WebElement labelPopups;
	
	@FindBy(xpath="//a[@href='/Home/Links']")
	private WebElement labelLinks;
	
	@FindBy(xpath="//a[@href='/Home/CssProperty']")
	private WebElement labelCss;
	
	@FindBy(xpath="//a[@href='/Home/Iframe']")
	private WebElement labelIframe;
	
	
	@FindBy(xpath="//a[@href='#tab_2']")
	private WebElement labelUnlearing;
	
	@FindBy(xpath="//a[@href='#tab_3']")
	private WebElement labelWaysofunlearning;
	
	@FindBy(xpath="//a[@href='#tab_1']")
	private WebElement labelPlantosucced;
	
	@FindBy(xpath="//*[@id='b1']")
	private WebElement labelTesting;
	
	@FindBy(xpath="//*[@id='b2']")
	private WebElement labelJava;
	
	@FindBy(xpath="//*[@id='b3']")
	private WebElement labelNet;
	
	@FindBy(xpath="//*[@id='b4']")
	private WebElement labelDatabase;
	
	@FindBy(xpath="//a[@href='#tab_2']")
	private WebElement labelsubMenu;
	
	@FindBy(xpath="//*[@id='selbtn']")
	private WebElement labelSelenium;
	
	@FindBy(xpath="(//*[@class='dropbtn'])[1]")
	private WebElement labelTesting1;
	
	@FindBy(xpath="//*[@id='manualbtn']")
	private WebElement labelManualtesting;
	
	@FindBy(xpath="//*[@id='dbbtn']")
	private WebElement labelDbtesting;
	
	@FindBy(xpath="//*[@id='unitbtn']")
	private WebElement labelUnitTesting;
	
//	@FindBy(xpath="//*[@id='file']")
//	private WebElement  chooseFileBtn;
	
//	@FindBy(xpath="//*[@id='fileName']")
//	private WebElement fileNameTxt;
//	
//	@FindBy(xpath="//*[@class='btn btn-success']")
//	private WebElement uploadBtn;
	
	@FindBy(xpath="//input[@id='file']")
	private WebElement chooseFileBtn1;

	@FindBy(xpath="//input[@id='fileName']")  // FIXED////input[@id='fileName']
	private WebElement fileNameTxt;

	@FindBy(xpath = "//button[@onclick='return UploadImage();']")   
	private WebElement uploadBtn;
	
	
	
	@FindBy(xpath="//*[@id='txtSingleAutoComplete']")
	private WebElement labelTags;
	
	@FindBy(xpath="//a[@href=\"#tab_2\"]")
	private WebElement labelMultiplevalue;
	
	@FindBy(xpath="//*[@class=\"slider-handle min-slider-handle round\"]")
	private WebElement labelSlidermove;
	
	@FindBy(xpath="//h1")
	private WebElement headerEmployee_details;
	
	@FindBy(xpath="//span[text()='Logout']")
	private WebElement logoutButton;

	
	
	
	
	
	
	
	
	
	
	
	public HomePage(WebDriver driver) {
        this.driver = driver;  // assign driver
		PageFactory.initElements(driver, this);
	}
	
	public void clickAndVerifyLableEmployee() throws InterruptedException {
		Thread.sleep(1000);
		boolean result = labelEmployee.isDisplayed();
		System.out.println("Lable Employee is displyed = "+result);
		Thread.sleep(1000);
		labelEmployee.click();
		Thread.sleep(1000);

	}
	
	public void VerifySubOptionsOfEmployeeLable() throws InterruptedException {
		Thread.sleep(1000);
		boolean result = labelCreate.isEnabled();
		System.out.println("Lable Create is Enabled = "+result);
		Thread.sleep(1000);
		boolean result1 = labelSearch.isEnabled();
		System.out.println("Lable Search is Enabled = "+result1);	
		Thread.sleep(1000);
	}
	
	public void clickAndVerifyLableCreate() throws InterruptedException {
		Thread.sleep(1000);
		boolean result = labelCreate.isDisplayed();
		System.out.println("Lable create is displyed = "+result);
		Thread.sleep(1000);
		labelCreate.click();
		Thread.sleep(1000);
	}
		
		
//		public void clickAndVerifyLableSearch() throws InterruptedException {
//			Thread.sleep(1000);
//			boolean result = labelSearch.isDisplayed();
//			System.out.println("Lable search is displyed = "+result);
//			Thread.sleep(1000);
//			labelSearch.click();
//			Thread.sleep(1000);
//
//	}
	
		public void clickAndVerifyLablemore() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelMore.isDisplayed();
			System.out.println("Lable more is displyed = "+result);
			Thread.sleep(1000);
			labelMore.click();
			Thread.sleep(1000);

	}
	
		public void clickAndVerifyLablemultipletabs() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelMultipletabs.isDisplayed();
			System.out.println("Lable multipletabs is displyed = "+result);
			Thread.sleep(1000);
			labelMultipletabs.click();
			Thread.sleep(1000);

	}
		
		public void clickAndVerifyLableUnlearing() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelUnlearing.isDisplayed();
			System.out.println("Lable Unlearing is displyed = "+result);
			Thread.sleep(1000);
	      	labelUnlearing.click();
			Thread.sleep(1000);

	}
		
		public void clickAndVerifyLabelmenu() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelMenu.isDisplayed();
			System.out.println("Label menu is displyed"+result);
			Thread.sleep(1000);
			labelMenu.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifyLabelTesting() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelTesting.isDisplayed();
			System.out.println("Label Testing is displyed"+result);
			Thread.sleep(1000);
			labelTesting.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifylabelJava() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelJava.isDisplayed();
			System.out.println("Label Java is displyed"+result);
			Thread.sleep(1000);
			labelJava.click();
			Thread.sleep(1000);
			
		}
		
		public void clickAndVerifylabelNet() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelNet.isDisplayed();
			System.out.println("Label Net is displyed"+result);
			Thread.sleep(1000);
			labelNet.click();
			Thread.sleep(1000);
			
		}
		
		public void clickAndVerifylabelDatabase() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelDatabase.isDisplayed();
			System.out.println("Label Database is displyed"+result);
			Thread.sleep(1000);
			labelDatabase.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifylabelSubmenu() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelsubMenu.isDisplayed();
			System.out.println("Label subMenu is displyed"+result);
			Thread.sleep(1000);
			labelsubMenu.click();
			Thread.sleep(1000);
			
		}
		
//		public void clickAndVerifylabelTesting1() throws InterruptedException {
//			Thread.sleep(1000);
//			boolean result = labelTesting1.isDisplayed();
//			System.out.println("Label Testing1 is displyed"+result);
//			Thread.sleep(1000);
//			labelTesting1.click();
//			Thread.sleep(1000);
//			
//		}
		
		public void clickAndVerifylabelSelenium() throws InterruptedException {
			Thread.sleep(1000);
			Actions actions = new Actions(driver);
			actions.moveToElement(labelTesting1)   // hover Testing1
            .moveToElement(labelSelenium)   // move to Selenium submenu
            .click()                        // click Selenium
            .build()
            .perform();

     System.out.println("Hovered Testing1 and clicked Selenium in one action chain.");
 
			
//			
//			boolean result = labelSelenium.isDisplayed();
//			System.out.println("Label Selenium is displyed"+result);
//			Thread.sleep(1000);
//			labelSelenium.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifylabelAutocomplete() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelAutocomplete.isDisplayed();
			System.out.println("Label Autocomplete is displyed"+result);
			Thread.sleep(1000);
			labelAutocomplete.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifylabelCollapsible() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelCollapsible.isDisplayed();
			System.out.println("Label Collapsible is displyed"+result);
			Thread.sleep(1000);
			labelCollapsible.click();
			Thread.sleep(1000);
			
		}
		public void clickAndVerifylabelImage() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelImage.isDisplayed();
			System.out.println("Label Image is displyed"+result);
			Thread.sleep(1000);
			labelImage.click();
			Thread.sleep(1000);
		}
			
		public void clickAndVerifylabelSlider() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = labelSlider.isDisplayed();
			System.out.println("Label Slider is displyed"+result);
			Thread.sleep(1000);
			labelSlider.click();
			Thread.sleep(1000);
		}
		
		
		public void clickAndVerifylogoutButton() throws InterruptedException {
			Thread.sleep(1000);
			boolean result = logoutButton.isDisplayed();
			System.out.println("Label logoutButton is displyed"+result);
			Thread.sleep(1000);
			logoutButton.click();
			Thread.sleep(1000);
		}
		public void moveSlider() throws InterruptedException {

		    Thread.sleep(1000);

		    Actions actions = new Actions(driver);

		    
		    actions.clickAndHold(labelSlidermove)
		           .moveByOffset(80, 0)    // X = 80 pixels, Y = 0
		           .release()
		           .perform();

		    System.out.println("Slider moved successfully.");
		}
		
		public void moveSliderRight() throws InterruptedException {
		    Thread.sleep(500);

		    Actions actions = new Actions(driver);

		    actions.clickAndHold(labelSlidermove)
		           .moveByOffset(100, 0)  // 
		           .release()
		           .perform();

		    System.out.println("Slider moved to RIGHT.");
		}
		public void moveSliderLeft() throws InterruptedException {
		    Thread.sleep(500);

		    Actions actions = new Actions(driver);

		    actions.clickAndHold(labelSlidermove)
		           .moveByOffset(-100, 0)  //  LEFT
		           .release()
		           .perform();

		    System.out.println("Slider moved to LEFT.");
		}
		
		 public void clickAndEnterFileName(String FileName) throws InterruptedException {
				Thread.sleep(300);
				fileNameTxt.click();
				Thread.sleep(300);
				fileNameTxt.clear();
				Thread.sleep(300);
				fileNameTxt.sendKeys(FileName);
				Thread.sleep(300);
				
			  }
		
		public void uploadImage(String fullFilePath, String name) {
		    try {
		        // Step 1: Upload file (choose file input)
		        chooseFileBtn1.sendKeys(fullFilePath);
		        System.out.println("File path sent: " + fullFilePath);

		        // Step 2: Enter name
		        fileNameTxt.clear();
		        fileNameTxt.sendKeys(name);
		        System.out.println("Entered name: " + name);

		        // Step 3: Click Upload button using JS (more reliable)
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("arguments[0].click();", uploadBtn);
		        System.out.println("Upload button clicked successfully!");
		    } catch (Exception e) {
		        System.out.println("Upload failed: " + e.getMessage());
		    }
		
		    
		}

		public void clickAndVerifyuploadBtn() {
			// TODO Auto-generated method stub
			
		}
		
	
		
}
