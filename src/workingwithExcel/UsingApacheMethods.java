package workingwithExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;

public class UsingApacheMethods 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream f=new FileInputStream("C:\\Users\\himalesh nalam\\newautomationworkspace\\SeleniumLearningProject\\DataFetch\\testdata.xlsx");
		Workbook w=WorkbookFactory.create(f);
		Sheet s=w.getSheet("login");
		Row r1=s.getRow(1);
		Cell c1=r1.getCell(0);
		//double username=c1.getNumericCellValue();
		//String username=c1.getStringCellValue();
		String username=NumberToTextConverter.toText(w.getSheet("login").getRow(1).getCell(0).getNumericCellValue()); //used to get numeric value
		System.out.println("username value: "+username);		
		String password=w.getSheet("login").getRow(1).getCell(1).getStringCellValue(); //right way to fetch in single step
		System.out.println("password value: "+password);
	}
}
