package vr_Tiger;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CreateOrgTest_json {
	
   @Test
	public void VrTestReadDataFromRunTime() throws EncryptedDocumentException, IOException, ParseException {
	   JSONParser parser =  new JSONParser();
       Object obj = parser.parse(new FileReader(("C:\\Users\\Admin\\Desktop\\DATA\\appCommonData.json")));
       JSONObject map = (JSONObject)obj;
        String URL = map.get("url").toString();	
		String BROWSER = map.get("browser").toString();
		String USERNAME = map.get("username").toString();
		String PASSWORD = map.get("password").toString();
	    Random rand = new Random();
		int randomInt = rand.nextInt(1000);
		FileInputStream fis2 = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\testData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("Org");
		Row row = sh.getRow(1);
		String orgName = row.getCell(2).toString() + randomInt;
		wb.close();
		WebDriver  driver = null;
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}else if (BROWSER.equals("firefox")){
			driver= new FirefoxDriver();
			}else if(BROWSER.equals("edge")) {
				driver = new EdgeDriver();
			}else {
				driver = new ChromeDriver();
			}
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@class='btn btn-primary sbutton']")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.id("Accounts_listView_basicAction_LBL_ADD_RECORD")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		WebElement Admin = driver.findElement(By.id("menubar_item_right_Administrator"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(Admin));
	    driver.findElement(By.id("menubar_item_right_Administrator")).click();
		driver.findElement(By.id("menubar_item_right_LBL_SIGN_OUT")).click();
   }

}
