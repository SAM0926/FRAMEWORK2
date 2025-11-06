package practice.pom.repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SampleTestWihoutPOM {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("http://localhost:8888");
		WebElement  ele1 = driver.findElement(By.id("username"));
		WebElement  ele2= driver.findElement(By.id("password"));
		WebElement  ele3 = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
        ele1.sendKeys("admin");
        ele2.sendKeys("admin");
         driver.navigate().refresh();
		
		  ele1.sendKeys("admin"); 
		  ele2.sendKeys("admin");
		 
            ele3.click();
   
        
	}

}
