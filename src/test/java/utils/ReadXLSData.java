package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ReadXLSData {

	@DataProvider(name="exceldata")
	public Object[][] getdata(Method m) throws EncryptedDocumentException, IOException
	{
		
		String excelsheetname = m.getName();
		File f = new File("C:\\Drive G\\Framework\\FirstFramework\\src\\test\\resources\\testdata\\Testdata.xlsx");// to get the path
		FileInputStream fs = new FileInputStream(f); // readfile
		Workbook wb = WorkbookFactory.create(fs);
		
		Sheet sheetname = wb.getSheet(excelsheetname);
		
		
		int totalrow = sheetname.getLastRowNum();
		Row rowcells = sheetname.getRow(0);
		int totalcols = rowcells.getLastCellNum();
		
		DataFormatter format = new DataFormatter();
		
		String testdata[][] = new String[totalrow][totalcols];
		
		for (int i=1;i<=totalrow;i++)
		{
			for(int j=0;j<totalcols;j++)
			{
				testdata[i-1][j]=format.formatCellValue(sheetname.getRow(i).getCell(j));
			}
		}
		
		return testdata;
		
		
	}
	
	
	
}
