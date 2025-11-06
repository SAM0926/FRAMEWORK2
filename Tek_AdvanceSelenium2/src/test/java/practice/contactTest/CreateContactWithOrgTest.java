package practice.contactTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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

public class CreateContactWithOrgTest {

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
		Row row = sh.getRow(7);
		String orgName = row.getCell(2).toString() + randomInt;
		String lastName = row.getCell(3).toString() + randomInt;
		wb.close();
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
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.id("Accounts_listView_basicAction_LBL_ADD_RECORD")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		WebElement ele2 = driver
				.findElement(By.xpath("//button[@class='btn changeDetailViewMode cursorPointer' and @type='button']"));
		System.out.println(ele2.getText());
		Actions act = new Actions(driver);
		act.moveToElement(ele2).click(ele2).perform();
		String accountName = driver.findElement(By.className("accountname")).getText();
		if (accountName.contains(orgName)) {
			System.out.println(orgName + "is Created ==PASS");
		} else {
			System.out.println(orgName + "is Not Created == FAIL");
		}
		WebElement ele3 = driver.findElement(By.xpath("//a[@id='menubar_item_Contacts']"));
		Actions a = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		wait.until(ExpectedConditions.visibilityOf(ele3));
		a.moveToElement(ele3).click().build().perform();

		driver.findElement(By.xpath("//button[@id='Contacts_listView_basicAction_LBL_ADD_RECORD']")).click();
		driver.findElement(By.id("Contacts_editView_fieldName_lastname")).sendKeys(lastName);
		driver.findElement(By.id("Contacts_editView_fieldName_account_id_select")).click();
		Set<String> w = driver.getWindowHandles();
		Iterator<String> it = w.iterator();
		while (it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);
			String actUrl = driver.getCurrentUrl();
			if (actUrl.contains("module=Accounts")) {
				break;
			}
		}
		driver.findElement(By.id("searchvalue")).sendKeys(orgName);
		driver.findElement(By.id("popupSearchButton")).click();
		driver.findElement(By.id("//tbody/tr[contains(text(),'" + orgName + "']")).click();
		Set<String> w1 = driver.getWindowHandles();
		Iterator<String> it1 = w1.iterator();
		while (it1.hasNext()) {
			String windowId2 = it1.next();
			driver.switchTo().window(windowId2);
			String parentUrl = driver.getCurrentUrl();
			if (parentUrl.contains("module=Contacts")) {
				break;
			}
		}

		// driver.quit();
	}

}
