package dataReader;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
@Test
public class ExcelDataReader {
    public void excelConnectionRead() throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\PropaDatta\\IdeaProjects\\cucumber-project\\src\\test\\resources\\TestData-1.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);// workbook open
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int rowNumber = sheet.getPhysicalNumberOfRows();
        System.out.println(rowNumber);

        int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
        System.out.println(columnCount);

        String DontKnow = sheet.getRow(1).getCell(0).getStringCellValue();
        System.out.println(DontKnow);

    }
}
