package vr_Tiger;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VrTigerFT_TestCases {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("http://localhost:8888");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin");
		driver.findElement(By.xpath("//button[@class='btn btn-primary sbutton']")).click();
		/*
		 * System.out.println(driver.getTitle());
		 * driver.findElement(By.linkText("Organizations")).click();
		 * System.out.println(driver.getTitle());
		 * driver.findElement(By.id("Accounts_listView_basicAction_LBL_ADD_RECORD")).
		 * click(); System.out.println(driver.getTitle());
		 * driver.findElement(By.name("accountname")).sendKeys("TCS_00020");
		 * driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		 * System.out.println(driver.getTitle());
		 */
		// calendarIT
		/*
		 * driver.findElement(By.id("menubar_item_Calendar")).click();
		 * driver.findElement(By.xpath("//button[@class='btn addButton']")).click();
		 * WebElement formBtn = driver.findElement(By.xpath(
		 * "(//div[@id='globalmodal']//button[@id='goToFullForm'])[2]")); WebDriverWait
		 * wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * wait.until(ExpectedConditions.elementToBeClickable(formBtn));
		 * formBtn.click();
		 * driver.findElement(By.xpath("(//div[@class='chzn-drop'])[10]")).click();
		 */
		// LeadFT
		/*
		 * driver.findElement(By.id("menubar_item_Leads")).click();
		 * driver.findElement(By.id("Leads_listView_basicAction_LBL_ADD_RECORD")).click(
		 * ); driver.findElement(By.id("Leads_editView_fieldName_lastname")).click();
		 * driver.findElement(By.id("Leads_editView_fieldName_phone"));
		 * driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		 */
		// ProductFT
		driver.findElement(By.id("menubar_item_Products")).click();
		driver.findElement(By.id("Products_listView_basicAction_LBL_ADD_RECORD")).click();
		driver.findElement(By.xpath("(//span[text()='Select an Option'])[1]")).click();
        driver.findElement(By.id("Products_editView_fieldName_productname"));
        driver.findElement(By.className("btn btn-success"));
	}

}
