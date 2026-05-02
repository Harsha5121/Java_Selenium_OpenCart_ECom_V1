package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

	public class DataProviders {

	    @DataProvider(name = "LoginData")
	    public String[][] getLoginData() throws IOException {

	        // Excel file path
	        String path = ".//testData//LoginData.xlsx";

	        // Create object of ExcelUtility
	        ExcelUtility xlutil = new ExcelUtility(path);

	        // Sheet name
	        String sheetName = "Sheet1";

	        // Get total rows & columns
	        int totalRows = xlutil.getRowCount(sheetName);
	        int totalCols = xlutil.getCellCount(sheetName, 1);

	        // Create 2D array
	        String loginData[][] = new String[totalRows][totalCols];

	        /*
	         Excel Format:
	         Row 0 -> Headers (Username | Password)
	         Row 1 -> Actual Data starts
	        */

	        for (int i = 1; i <= totalRows; i++) { // Rows
	            for (int j = 0; j < totalCols; j++) { // Columns

	                loginData[i - 1][j] = xlutil.getCellData(sheetName, i, j);
	            }
	        }
	       
	        return loginData;
	    }
	}


