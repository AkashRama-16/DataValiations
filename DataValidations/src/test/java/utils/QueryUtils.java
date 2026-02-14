package utils;

import java.util.Map;

public class QueryUtils {

    public String getQuery(String sheetName, String metrics) {
        ExcelData excelData = new ExcelData();
        Map<String, Map<String, String>> sheetData;
        try {
            sheetData = excelData.getData(sheetName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read data from sheet: " + sheetName, e);
        }

        Map<String, String> data = sheetData.get(metrics);
        if (data == null) {
            throw new RuntimeException("Test case not found: " + metrics);
        }

        String table = data.get("tableName");
        String dateField = data.get("dateColoum");
        String startDate = data.get("startDate");
        String endDate = data.get("endDate");
        String queryTemplate = data.get("queryTemplate");

        if (table == null || dateField == null || startDate == null || endDate == null || queryTemplate == null) {
            throw new RuntimeException("Missing required data fields for test case: " + metrics);
        }

        // Replace placeholders in the query template
        String query = queryTemplate
                .replace("{table}", table)
                .replace("{Date}", dateField)
                .replace("{start}", startDate)
                .replace("{end}", endDate);

        return query;
    }
}