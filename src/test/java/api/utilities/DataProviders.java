package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;


public class DataProviders {
	
	
	@DataProvider(name = "userData")
	public Object[][] getAllData() throws IOException{
		
		String path = "C:\\Users\\manis\\eclipse-workspace\\RestAssuredDemo\\test_data\\userData.xlsx";
		
		ExcelUtility eu = new ExcelUtility(path);
		
		String sheetName = "Sheet1";
		
		int rowNo = eu.getRowCount(sheetName);
		
		int colNo = eu.getCellCount(sheetName, 0);
		
		Object[][] data = new Object[rowNo-1][colNo];
		
		for(int i = 1; i<rowNo; i++) {
			
			for(int j = 0; j<colNo; j++) {
				
				data[i-1][j] = eu.getData(sheetName, i, j) ;
			}
		}
		
		return data;
	}
	
	@DataProvider(name = "username")
	public Object[] getUserData() throws IOException{
		
		String path = "C:\\Users\\manis\\eclipse-workspace\\RestAssuredDemo\\test_data\\userData.xlsx";
		
		ExcelUtility ex = new ExcelUtility(path);
		
		int rowCount = ex.getRowCount("Sheet1");
		
		String[] data = new String[rowCount-1];
		
		for(int i = 1; i<rowCount; i++) {
				
				data[i-1] = ex.getData("Sheet1", i, 1);
			
		}
		
		return data;
	}


}
