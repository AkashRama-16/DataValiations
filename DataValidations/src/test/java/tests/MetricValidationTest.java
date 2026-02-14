package tests;

import base.Base;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utils.CalculationUtils;
import utils.ExcelData;
import utils.QueryUtils;
import utils.SQLServerDBUtils;

import java.math.BigDecimal;
import java.util.Map;

public class MetricValidationTest extends Base {

    @Test
    @Parameters({"sheetName"})
    public void validateMetrics(String sheetName) throws Exception {

        ExcelData excel = new ExcelData();
        Map<String, Map<String, String>> allData = excel.getData(sheetName);

        for (String metrics : allData.keySet()) {
            Map<String, String> row = allData.get(metrics);

            // Construct query
            QueryUtils queryUtils = new QueryUtils();
            String query = queryUtils.getQuery(sheetName, metrics);

            System.out.println("Running test case: " + metrics);
            System.out.println("Query: " + query);

            // Platform and DB data
            BigDecimal platformData = new BigDecimal(row.get("platformData"));
            BigDecimal dbData = SQLServerDBUtils.executeMetricQuery(con, query);

            // Calculate deviation
            BigDecimal deviation = CalculationUtils.calculateDeviation(platformData, dbData);

            // Determine pass/fail
            boolean pass = CalculationUtils.isPass(deviation);

            // Write back results
            excel.witeData(sheetName, metrics, "dbData", dbData.toString());
            excel.witeData(sheetName, metrics, "deviation", String.format("%.2f", deviation));
            excel.witeData(sheetName, metrics, "status", pass ? "Pass" : "Fail");

            System.out.printf("Test Case: %s, Platform: %s, DB: %s, Deviation: %.2f%%, Status: %s%n",
                    metrics, platformData, dbData, deviation, pass ? "Pass" : "Fail");
        }
    }
}