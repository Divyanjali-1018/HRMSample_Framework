package com.comcast.hrm.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromExcel(String workbook, int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String value=wb.getSheet(workbook).getRow(row).getCell(cell).getStringCellValue();
		return value;
	}
	
	public int getRowNumber(String workbook) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int rownum=wb.getSheet(workbook).getLastRowNum();
		return rownum;
	}
	public int getColNum(String workbook) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sheet=wb.getSheet(workbook);
		int rownum=sheet.getLastRowNum();
		int cellNum = 0;
		for(int i=1;i<rownum;i++) {
			Row row = sheet.getRow(i);
			cellNum=row.getPhysicalNumberOfCells();
		}
		return cellNum;
	}
	
	@SuppressWarnings("deprecation")
	public void writeDataToExcel(String workbook, int row,int cell,String valueToSet) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Cell cel=wb.getSheet(workbook).getRow(row).getCell(cell);
		cel.setCellType(CellType.STRING);
		cel.setCellValue(valueToSet);
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestData.xlsx");
		wb.write(fos);
		wb.close();
}
}
