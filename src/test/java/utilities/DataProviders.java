package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	// Data provider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_LoginData.xlsx"; // taking xl file from testData
		
		ExcelUtility xlutil=new ExcelUtility(path); // creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1",1);
		
		String logindata[][]=new String[totalrows][totalcols]; // created two dimension array to store
		
		for(int i=0; i<totalrows;i++)   //1 reading the data from xl and storing in two dimensional array
		{
			for(int j=0; j<totalcols; j++) // 0   i is row j is col
			{
				//logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j);  //1, 0
				logindata[i][j]= xlutil.getCellData("Sheet1", i+1, j); 
			}
				
		}
		return logindata;   // returning two dimensional array
	
	}
	
	// DataProvider 2 add here
	// DataProvider 3
	// DataProvider 4
	// DataProvider 5
	
	
	}



