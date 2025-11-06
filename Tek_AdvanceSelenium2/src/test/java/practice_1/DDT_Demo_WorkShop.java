package practice_1;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DDT_Demo_WorkShop {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\commonData.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
		ChromeOptions opt = new ChromeOptions();
		opt.setAcceptInsecureCerts(true);  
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
			opt.setAcceptInsecureCerts(true);  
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
		wb.close();
		Random rand = new Random();
		String randomFirst = firstNames[rand.nextInt(firstNames.length)];
		String randomLast  = lastNames[rand.nextInt(lastNames.length)];
		String email = randomFirst.toLowerCase() + randomLast.toLowerCase() + rand.nextInt(1000) + "@gmail.com";
	    int password = rand.nextInt(1000000);
	    System.out.println(String.valueOf(password));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript(
		  "document.getElementById('gender-male').click();" +
		    "document.getElementById('FirstName').value='" + randomFirst + "';" +
		    "document.getElementById('LastName').value='" + randomLast + "';" +
		    "document.getElementById('Email').value='" + email + "';" +
		    "document.getElementById('Password').value='" + String.valueOf(password) + "';" +
		    "document.getElementById('ConfirmPassword').value='" + String.valueOf(password) + "';" +
		    "document.getElementById('register-button').click();"
		);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlToBe("https://demowebshop.tricentis.com/registerresult/1"));
		driver.findElement(By.xpath("//input[contains(@class,'register-continue-button')]")).click();

	}

}
