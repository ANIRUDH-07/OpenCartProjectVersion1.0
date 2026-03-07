package utilities ;

import java.io.IOException;

import org.testng.annotations.DataProvider;



public class dataprovider{
	@DataProvider(name="logintest")
public String [][] getData() throws IOException
{
	String path= ".\\testData\\Opencart_LoginData.xlsx";//taking xl file from testData

	
	excelutilities xl = new excelutilities(path);
	int rows=xl.getRowCount("Sheet1");
	int columns=xl.getCellCount("Sheet1",1);
	
	String logindata[][]=new String[rows][columns];
	
	for (int i=1;i<=rows;i++) 
	{
		for(int j=0;j<columns;j++) 
		{
			logindata[i-1][j]=xl.getCellData("Sheet1",i,j);
		}
	}
	return logindata ; 
	
}
}