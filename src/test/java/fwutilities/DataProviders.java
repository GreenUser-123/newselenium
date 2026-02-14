package fwutilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_LoginData.xlsx";//taking xl file from testData
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");	
		int totalcols=xlutil.getCellCount("Sheet1",1);
				
		String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
			for(int j=0;j<totalcols;j++)  //0    i is rows j is col
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1",i, j);  //1,0
			}
		}
	return logindata;//returning two dimension array
				
	}

	@DataProvider(name="searchdata")
	public String[][] getdata() throws IOException{
		
		String path=".\\testdata1\\Testdata2.xlsx";
		
		ExcelUtility xcl=new ExcelUtility(path);
		
		int totalrows=xcl.getRowCount("Sheet1");
		int totalcol=xcl.getCellCount("Sheet1",1);
		
		String productdata[][]=new String[totalrows][totalcol];
		
		for(int i=1;i<=totalrows;i++) 
		{
			for(int j=0;j<totalcol;j++)
			{
				productdata[i-1][j]=xcl.getCellData("Sheet1", i, j);
			}
		}
		return productdata;
	}
		
	@DataProvider(name="searchdata2")	
	public String[][] getdata2() throws IOException{
		
		String path=".\\testdata1\\Testdata3.xlsx";
		
		ExcelUtility xcl2=new ExcelUtility(path);
		
		int totalrow=xcl2.getRowCount("Sheet1");
		int totalcol=xcl2.getCellCount("Sheet1",1);
		
		String productdata[][]=new String[totalrow][totalcol];
		
		for(int i=1;i<=totalrow;i++)
		{
			for(int j=0;j<totalcol;j++) {
				
				productdata[i-1][j]=xcl2.getCellData("Sheet1", i, j);
			}
		}
		return productdata;
	}

	
		
		
	}



