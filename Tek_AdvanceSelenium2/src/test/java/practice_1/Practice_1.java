package practice_1;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.io.FileHandler;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practice_1 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\commonData.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER = pobj.getProperty("broswer");
		String URL = pobj.getProperty("url");
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-save-password-bubble");
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-autofill-keyboard-accessory-view");
		opt.addArguments("--disable-autofill");
		opt.addArguments("--disable-popup-blocking");
		opt.addArguments("--incognito");
		driver = new ChromeDriver(opt);
		}else if(BROWSER.equals("firefox")) {
			FirefoxOptions opt1 = new FirefoxOptions(); 
			FirefoxProfile profile = new FirefoxProfile(); 
			profile.setPreference("signon.rememberSignons", false); 
			profile.setPreference("dom.webnotifications.enabled", false); 
			profile.setPreference("signon.autofillForms", false); 
			profile.setPreference("dom.disable_open_during_load", false); 
			profile.setPreference("browser.privatebrowsing.autostart", true);
			opt1.setProfile(profile);
			driver = new FirefoxDriver(opt1);
		}else if (BROWSER.equals("edge")) {
			EdgeOptions opt2 = new EdgeOptions();
			opt2.addArguments("--disable-save-password-bubble");
			opt2.addArguments("--disable-notifications");
			opt2.addArguments("--disable-autofill");
			opt2.addArguments("--disable-popup-blocking");
			opt2.addArguments("--inprivate");
			driver = new EdgeDriver(opt2);
		}else {
			ChromeOptions opt = new ChromeOptions();
			opt.addArguments("--disable-save-password-bubble");
			opt.addArguments("--disable-notifications");
			opt.addArguments("--disable-autofill-keyboard-accessory-view");
			opt.addArguments("--disable-autofill");
			opt.addArguments("--disable-popup-blocking");
			opt.addArguments("--incognito");
			driver = new ChromeDriver(opt);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		String title = driver.getTitle();
		System.out.println(title);
		driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();
		FileInputStream fis2 = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\testData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("Register");
		int rowCount = sh.getLastRowNum();
		String[] firstNames = new String[rowCount];
		String[] lastNames = new String[rowCount];
		for(int i=1;i<=rowCount;i++) {
			Row row = sh.getRow(i);
			firstNames[i-1] = row.getCell(0).toString();
			lastNames[i-1] = row.getCell(1).toString();
			}
		Random rand = new Random();
		String randomFirst = firstNames[rand.nextInt(firstNames.length)];
		String randomLast  = lastNames[rand.nextInt(lastNames.length)];
		String email = randomFirst.toLowerCase() + randomLast.toLowerCase() + rand.nextInt(1000) + "@gmail.com";
	    int password = rand.nextInt(100000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.getElementById('gender-male').click();" + "document.getElementById('FirstName').value='Suresh';"
		+"document.getElementById('LastName').value='Kumar';"+"document.getElementById('Email').value='sureshkumar662@gmail.com';"+"document.getElementById('Password').value='678543';"
				+"document.getElementById('ConfirmPassword').value= '678543';"+"document.getElementById('register-button').click();");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlToBe("https://demowebshop.tricentis.com/registerresult/1"));
		driver.findElement(By.xpath("//input[contains(@class,'register-continue-button')]")).click();
		WebElement books = driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]"));
		wait.until(ExpectedConditions.elementToBeClickable(books));
		books.click();
		Select s = new Select(driver.findElement(By.id("products-orderby")));
		for(WebElement option : s.getOptions()) {
			System.out.println(option.getText());
			
		}
		s.selectByVisibleText("Price: Low to High");
		WebElement display = driver.findElement(By.id("products-pagesize"));
		wait.until(ExpectedConditions.visibilityOf(display));
		
		Select s1 = new Select(display);
		for(WebElement option2 : s1.getOptions()) {
			System.out.println(option2.getText());
		}
		s1.selectByVisibleText("8");
		WebElement view = driver.findElement(By.cssSelector("#products-viewmode"));
		wait.until(ExpectedConditions.visibilityOf(view));
		Select s2 = new Select(view);
		for(WebElement option3 : s2.getOptions()) {
			System.out.println(option3.getText());
		}
		s2.selectByIndex(1);
		WebElement image = driver.findElement(By.xpath("//img[@alt='Picture of Fiction']"));
		Rectangle rect = image.getRect();
		System.out.println(rect.getHeight());
		System.out.println(rect.getWidth());
		System.out.println(rect.getX());
		System.out.println(rect.getY());
		File screenshot = image.getScreenshotAs(OutputType.FILE);
		File dest = new File("../Tek/Screenshot/WebElement.png");
		FileHandler.copy(screenshot,dest);
		driver.findElement(By.xpath("//a[text()='Fiction']")).click();
		driver.findElement(By.cssSelector("input.add-to-cart-button")).click();
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Log out')]"))).click().build().perform();
		wait.until(ExpectedConditions.urlToBe("https://demowebshop.tricentis.com/"));
		a.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Log in')]"))).click().build().perform();
		a.moveToElement(driver.findElement(By.id("Email"))).sendKeys("sureshkumar662@gmail.com").keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("678543").
		build().perform();
		driver.findElement(By.cssSelector("input[value='Log in']")).click();
		driver.findElement(By.xpath("//span[@class='cart-label']")).click();
		Select s4 = new Select(driver.findElement(By.id("CountryId")));
		for(WebElement option4 : s4.getOptions()) {
			System.out.println(option4.getText());
		}
		s4.selectByValue("41");
		Select s5 = new Select(driver.findElement(By.id("StateProvinceId")));
		s5.selectByValue("0");
		driver.findElement(By.cssSelector("input[name='estimateshipping']")).click();
		WebElement terms = driver.findElement(By.id("termsofservice"));
		terms.click();
		 boolean b1 = terms.isSelected();
		 if(b1) {
		System.out.println("terms of service is selected ");
		 }
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.id("BillingNewAddress_Company")).sendKeys("PWC");
		Select s6 = new Select(driver.findElement(By.id("BillingNewAddress_CountryId")));
		s6.selectByVisibleText("India");
		Select s7 = new Select(driver.findElement(By.id("BillingNewAddress_StateProvinceId")));
		s7.selectByIndex(0);
		driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Chennai");
		driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("No.12, 28th Street");
		driver.findElement(By.id("BillingNewAddress_Address2")).sendKeys("Adambakkam");
		driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("600088");
		driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9632587456");
		driver.findElement(By.id("BillingNewAddress_FaxNumber")).sendKeys("+91-44-2345678");
		driver.findElement(By.xpath("//input[@onclick='Billing.save()']")).click();
		driver.findElement(By.xpath("//input[@onclick='Shipping.save()']")).click();
		List<WebElement> shippingopt = driver.findElements(By.name("shippingoption"));
		boolean allenabled1 = true;
		for(WebElement option5 : shippingopt) {
			String v= option5.getAttribute("value");
			if(option5.isEnabled()) {
				System.out.println("Radio Button : "+ v + " is Enabled");
			}else { 
				System.out.println("Radio Button : "+ v +" is diabled");
				allenabled1 = false;
			}
		}
		if(allenabled1) {
			System.out.println("All Radio Buttons are Enabled");
		}else {
			System.out.println("All Radio Button are Disabled");
		}
		driver.findElement(By.id("shippingoption_0")).click();
		driver.findElement(By.cssSelector("input[onclick='ShippingMethod.save()']")).click();
		driver.findElement(By.id("paymentmethod_0")).click();
		driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']")).click();
		driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']")).click();
		driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']")).click();
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest1 = new File("../Tek/Screenshot/Webpage.png");
		FileHandler.copy(src,dest1);
		driver.findElement(By.xpath("//input[@class='button-2 order-completed-continue-button']")).click();
		
		
		
		
		 

	}

	private static Properties load(FileInputStream fis) {
		// TODO Auto-generated method stub
		return null;
	}

}
