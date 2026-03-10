package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelReader {

    public static Object[][] getExcelData() {

        Object[][] data = null;

        try {

            FileInputStream file =
            new FileInputStream("testdata/LoginData.xlsx");

            Workbook workbook =
            WorkbookFactory.create(file);

            Sheet sheet =
            workbook.getSheet("Sheet1");

            int rowCount =
            sheet.getPhysicalNumberOfRows();

            int colCount =
            sheet.getRow(0)
            .getPhysicalNumberOfCells();

            data =
            new Object[rowCount-1][colCount];

            for(int i=1;i<rowCount;i++) {

                for(int j=0;j<colCount;j++) {

                    Cell cell =
                    sheet.getRow(i).getCell(j);

                    if(cell == null) {

                        data[i-1][j] = "";

                    }
                    else {

                        data[i-1][j] =
                        cell.toString().trim();

                    }

                }

            }

            workbook.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return data;

    }

}