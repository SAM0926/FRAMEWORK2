package practice_1;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class RandomNumber {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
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
	    System.out.println("First Name: " + randomFirst);
	    System.out.println("Last Name: " + randomLast);
	    System.out.println("Email: " + email);
	    System.out.println("Password: " + password);
        
	}

}
