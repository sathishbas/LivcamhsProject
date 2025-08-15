package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public FileInputStream fis;
	public XSSFWorkbook wbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	String path;


	public ExcelUtility(String path) {
		this.path = path;
	}
	public int getRowCount(String SheetName) throws Exception {
		fis = new FileInputStream(path);
		wbook = new XSSFWorkbook(fis);	
		sheet = wbook.getSheet(SheetName);
		int rowCount = sheet.getLastRowNum();
		wbook.close();
		fis.close();
		return rowCount;
	}

	public int getCellCount(String SheetName, int rowCount) throws Exception {
		fis = new FileInputStream(path);
		wbook = new XSSFWorkbook(fis);	
		sheet = wbook.getSheet(SheetName);
		XSSFRow row = sheet.getRow(rowCount);
		int cellCount = row.getLastCellNum();
		wbook.close();
		fis.close();
		return cellCount;
	}

	public String getCellData(String SheetName, int rowCount, int colNum) throws Exception {
		fis = new FileInputStream(path);
		wbook = new XSSFWorkbook(fis);	
		sheet = wbook.getSheet(SheetName);
		row = sheet.getRow(rowCount);
		cell = row.getCell(colNum);
		DataFormatter formatter = new DataFormatter();
		String data;
		try {
			data = formatter.formatCellValue(cell);
		}
		catch(Exception e) {
			data = "";	
		}
		wbook.close();
		fis.close();
		return data;
	}
	public void setData(String SheetName, int rowCount, int column, String data) {
		File xlFile = new File(path);

	}

}
