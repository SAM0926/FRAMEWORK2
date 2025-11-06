package practice.contactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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



public class CreateContactWithSupportDate {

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
		Sheet sh = wb.getSheet("Contact");
		Row row = sh.getRow(4);
		String lastName = row.getCell(2).toString() + randomInt;
		wb.close();
		Date date = new Date();
		System.out.println(date.toString());
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String startDate = sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String endDate = sim.format(cal.getTime());
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@class='btn btn-primary sbutton']")).click();
		driver.findElement(By.id("menubar_item_Contacts")).click();
		driver.findElement(By.id("Contacts_listView_basicAction_LBL_ADD_RECORD")).click();
		driver.findElement(By.id("Contacts_editView_fieldName_lastname")).sendKeys(lastName);
		driver.findElement(By.id("Contacts_editView_fieldName_support_start_date")).clear();
		driver.findElement(By.id("Contacts_editView_fieldName_support_start_date")).sendKeys(startDate);
		driver.findElement(By.id("Contacts_editView_fieldName_support_end_date")).clear();
		driver.findElement(By.id("Contacts_editView_fieldName_support_end_date")).sendKeys(endDate);
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();

		WebElement ele2 = driver
				.findElement(By.xpath("//button[@class='btn changeDetailViewMode cursorPointer' and @type='button']"));
		Actions act = new Actions(driver);
		act.moveToElement(ele2).click(ele2).perform();
		String actStartDate = driver.findElement(By.id("_detailView_fieldValue_support_start_date")).getText();
		String actEndDate = driver.findElement(By.id("_detailView_fieldValue_support_end_date")).getText();
		System.out.println(actStartDate);
		System.out.println(actEndDate);
		if (actStartDate.trim().equals(startDate.trim())) {
			System.out.println("SupportStartDate is created ===>PASS");
		} else {
			System.out.println("SupportStartDate is not created ===>FAIL");
		}
		if (actEndDate.trim().equals(endDate.trim())) {
			System.out.println("SupportEnDate is created ===>PASS");
		} else {
			System.out.println("SupportEndDate is not created ===>FAIL");
		}

		driver.quit();
	}
}
