package com.qa.ecommerces.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public static Workbook book;
	public static Sheet sheet;
	
	
	public Object[][] getExcelValues(String sheetName) {
		Object data[][] = null;
		
		try {
			FileInputStream fip = new FileInputStream("./src/test/resources/TestData/TestData.xlsx");
			book = WorkbookFactory.create(fip);
			sheet = book.getSheet(sheetName);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
		for(int row = 0; row<=sheet.getLastRowNum(); row++) {
			for(int col=0; col<=sheet.getRow(0).getLastCellNum(); col++) {
				data[row][col] = sheet.getRow(row).getCell(col);
			}
		}
		return data;
	}

}
