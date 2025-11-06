package practice.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateOrgWithIndustryTest_02 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\commonData1.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		Random rand = new Random();
		int randomInt = rand.nextInt(1000);
		FileInputStream fis2 = new FileInputStream("C:\\Users\\Admin\\Desktop\\DATA\\testData.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet("Org");
		Row row = sh.getRow(4);
		String orgName = row.getCell(2).toString() + randomInt;
		String Industry = row.getCell(3).toString().trim();
		String Type = row.getCell(4).toString().trim();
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
		WebElement ele= driver.findElement(By.xpath("(//span[text()='Select an Option'])[1]"));
		Actions act=new Actions(driver);
		act.moveToElement(ele).click().perform();
		List<WebElement> el =driver.findElements(By.xpath("(//ul[@class='chzn-results'])[2]//li"));
		boolean selected1 = false;
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		wait.until(ExpectedConditions.visibilityOfAllElements(el));
		for(WebElement options : el) {
			String cat = options.getText().trim();
			if(cat.equalsIgnoreCase(Industry)) {
				options.click();
				selected1 =true;
				break;
			}
		}
		WebElement ele1 = driver.findElement(By.xpath("(//span[text()='Select an Option'])[2]"));
		act.moveToElement(ele1).click().perform();
		List<WebElement> el1 = driver.findElements(By.xpath("(//ul[@class='chzn-results'])[4]//li"));
		boolean selected2 = false;
		wait.until(ExpectedConditions.visibilityOfAllElements(el1));
		for(WebElement options2 : el1) {
			String type = options2.getText().trim();
			if(type.equalsIgnoreCase(Type)) {
				options2.click();
				selected2 = true;
				break;
			}
			
		}
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();  
		WebElement ele2 =   driver.findElement(By.xpath("//button[@class='btn changeDetailViewMode cursorPointer' and @type='button']"));  
		System.out.println(ele2.getText());
		act.moveToElement(ele2).click(ele2).perform();
		String actualIndutries = driver.findElement(By.xpath("(//span[@data-field-type='picklist'])[1]")).getText();
		if(actualIndutries.contains(Industry)) {
			System.out.println(Industry + "is Created ==PASS");
		}else {
			System.out.println(Industry + "is Not Created == FAIL");
		  
		} String actualType = driver.findElement(By.xpath("(//span[@data-field-type='picklist'])[3]")).getText();
		if(actualType.contains(Type)) {
			System.out.println(Type + "is Created ==PASS");
		}else {
			System.out.println(Type + "is Not Created == FAIL");
		}
	}

}
