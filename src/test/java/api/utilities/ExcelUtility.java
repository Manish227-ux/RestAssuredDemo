package api.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	FileInputStream f;
	XSSFWorkbook myWorkbook;
	XSSFSheet mySheet;
	XSSFRow myRow;
	XSSFCell myCell;
	
	String path;
	
	public ExcelUtility(String path) {
		
		this.path = path;
	}
	
	
	public int getRowCount(String sheetName) throws IOException {
		
		f = new FileInputStream(path);
		myWorkbook = new XSSFWorkbook(f);
		mySheet = myWorkbook.getSheet(sheetName);
		
		int rowCount = mySheet.getPhysicalNumberOfRows();
		
		myWorkbook.close();
		f.close();
		
		return rowCount;
		
	}
	
	public int getCellCount(String sheetName, int rowNo) throws IOException {
		
		f = new FileInputStream(path);
		myWorkbook = new XSSFWorkbook(f);
		mySheet = myWorkbook.getSheet(sheetName);
		myRow = mySheet.getRow(rowNo);
		
		int cellCount = myRow.getLastCellNum();
		
		myWorkbook.close();
		f.close();
		
		return cellCount;
	}
	
	public String getData(String sheetName, int rowNo, int cellNo) throws IOException {
		
		f = new FileInputStream(path);
		myWorkbook = new XSSFWorkbook(f);
		mySheet = myWorkbook.getSheet(sheetName);
		myRow = mySheet.getRow(rowNo);
		myCell = myRow.getCell(cellNo);
		
		DataFormatter df = new DataFormatter();
		
		String data;
		try {
			data = df.formatCellValue(myCell);
		} catch (Exception e) {
			
			data = "";
		}
		
		
		myWorkbook.close();
		f.close();
		
		return data;
		
	}

}
