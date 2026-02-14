package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelData {

    public Map<String, Map<String, String>> getData(String sheetname) throws Exception {
        Map<String, Map<String, String>> testData = new HashMap<>();

        InputStream fis = getClass().getClassLoader().getResourceAsStream("testdata.xlsx");
        //FileInputStream fis = new FileInputStream("./testdata.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetname);
        DataFormatter df = new DataFormatter();

        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getPhysicalNumberOfCells();

        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            String metrics = df.formatCellValue(row.getCell(0));

            Map<String, String> data = new HashMap<>();
            for (int j = 1; j < colCount; j++) {
                String key = df.formatCellValue(headerRow.getCell(j));
                String value = df.formatCellValue(row.getCell(j));
                data.put(key, value);
            }

            testData.put(metrics, data);
        }
        workbook.close();
        fis.close();
        return testData;
    }

    public void witeData(String sheetName,String metrics, String columnName , String value) throws Exception {

        String path = "src/test/resources/testdata.xlsx";
        FileInputStream fis = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        DataFormatter df = new DataFormatter();

        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getPhysicalNumberOfCells();

        int columnIndex = -1;

        // Find column index
        for (int i = 0; i < colCount; i++) {
            if (df.formatCellValue(headerRow.getCell(i)).trim().equalsIgnoreCase(columnName)) {
                columnIndex = i;
                break;
            }
        }
        if (columnIndex == -1) {
            throw new RuntimeException("Column not found: " + columnName);
        }
        // Find test case row
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            String cellValue = df.formatCellValue(row.getCell(0)).trim();

            if (cellValue.equalsIgnoreCase(metrics)) {

                Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                cell.setCellValue(value);
                break;
            }
        }
        fis.close(); // VERY IMPORTANT - close input first

        FileOutputStream fos = new FileOutputStream(path);
        workbook.write(fos);

        fos.close();
        workbook.close();
    }
}
