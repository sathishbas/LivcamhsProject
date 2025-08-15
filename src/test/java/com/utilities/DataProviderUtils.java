package com.utilities;

public class DataProviderUtils {
	@org.testng.annotations.DataProvider(name = "login", /*indices = {0,1,2},*/ parallel = !true)
	public String[][] getData() {
		
//		String[][] sheetdatas = ReadExcel.getsheetdata();
		String[][] data = new String [3][2];
			
		data[0][0] = "sathishbaskar22@gmail.com";
		data[0][1] = "Admin@123";
		
		data[1][0] = "sathishbaskar22+1@gmail.com";
		data[1][1] = "Admin@123";
		
		data[2][0] = "sathishbaskar22+2@gmail.com";
		data[2][1] = "Admin@123";
		return data;
	//return sheetdatas;
	}
}

//indices = {1,2}, is if want 1 and 3 to run only we can use this keyword
// name = "login", this is optional if remove we need to mention method name getdata in data provider class in test tag