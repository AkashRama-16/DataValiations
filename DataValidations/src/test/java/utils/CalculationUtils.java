package utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculationUtils {

    // Calculate deviation in percentage: ((platform - db)/platform) * 100
    public static BigDecimal calculateDeviation(BigDecimal platform, BigDecimal db) {
        if (platform.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO; // avoid division by zero
        }

        // (platform - db) / platform * 100
        BigDecimal deviation = platform.subtract(db)
                .divide(platform, 4, RoundingMode.HALF_UP) // 4 decimal places to avoid errors
                .multiply(BigDecimal.valueOf(100));

        return deviation;
    }

    // Pass if deviation <= 3%
    public static boolean isPass(BigDecimal deviation) {
        return deviation.abs().compareTo(BigDecimal.valueOf(3)) <= 0;
    }
}