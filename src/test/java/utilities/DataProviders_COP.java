package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

public class DataProviders_COP {

    @DataProvider(name="LoginData")
    public Object[][] getData() throws IOException {
    	System.out.println("Reading data from Excel...");
        String path = System.getProperty("user.dir") + "/testData/LoginData.xlsx";
        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("Sheet1");

        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][cols];

        for (int i = 1; i < rows; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < cols; j++) {
                data[i-1][j] = row.getCell(j).toString();
            }
        }

        wb.close();
        fis.close();
        return data;
    }
}