package practice.pom.repository;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SampleTestWithPOM {
	@FindBy(id="username")
	WebElement ele1;
	@FindBy(id="password")
	WebElement ele2;
	@FindBy(xpath="//button[contains(text(),'Sign in')]")
	WebElement ele3;
	@Test
	public void SampleTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("http://localhost:8888");
	    SampleTestWithPOM s = PageFactory.initElements(driver, SampleTestWithPOM.class);
		s.ele1.sendKeys("admin");
		s.ele2.sendKeys("admin");
		driver.navigate().refresh();
		s.ele1.sendKeys("admin");  
		s.ele2.sendKeys("admin");
		s.ele3.click();
		
	}
 
}
