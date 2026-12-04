/**
 * Day 2 - Language Fundamentals:
 * Monthly Usage Analyser demonstrating:
 *  - 1-D int[] array for 12 months
 *  - Slab constants (static final)
 *  - Total, average (with explicit double cast), max, and min
 *  - char grade computed via ternary operator
 *  - Integer overflow demonstration and fix using long
 *  - 2-D int[][] array for 3 houses across 12 months
 */
public class MonthlyUsageAnalyser {

    // Slab constants (monthly usage thresholds in kWh units)
    private static final int SLAB_LOW_MAX = 150;
    private static final int SLAB_MEDIUM_MAX = 300;
    private static final int SLAB_HIGH_MAX = 450;

    // Slab rate constants (in currency units per kWh)
    private static final double RATE_SLAB_1 = 3.50;
    private static final double RATE_SLAB_2 = 5.00;
    private static final double RATE_SLAB_3 = 7.25;

    private static final String[] MONTHS = {
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public static void main(String[] args) {
        // 1. 1-D int[] of 12 months for Primary House
        int[] monthlyUnits = {120, 145, 180, 260, 340, 410, 465, 430, 310, 220, 160, 135};

        int total = 0;
        int max = monthlyUnits[0];
        int min = monthlyUnits[0];
        int maxMonthIdx = 0;
        int minMonthIdx = 0;

        for (int i = 0; i < monthlyUnits.length; i++) {
            int units = monthlyUnits[i];
            total += units;
            if (units > max) {
                max = units;
                maxMonthIdx = i;
            }
            if (units < min) {
                min = units;
                minMonthIdx = i;
            }
        }

        // 2. Explicit type casting for accurate floating-point average
        int intDivisionAvg = total / monthlyUnits.length;
        double exactAverage = (double) total / monthlyUnits.length;
        int roundedDownAvg = (int) exactAverage;

        // 3. char grade via ternary operator (A = Eco, B = Moderate, C = High, D = Heavy)
        char grade = gradeForUsage(exactAverage);

        System.out.println("=== Monthly Usage Analyser (12 Months) ===");
        for (int i = 0; i < monthlyUnits.length; i++) {
            double bill = calculateSlabBill(monthlyUnits[i]);
            char monthGrade = gradeForUsage(monthlyUnits[i]);
            System.out.printf("%-3s : %3d units | Grade: %c | Bill: %.2f%n",
                    MONTHS[i], monthlyUnits[i], monthGrade, bill);
        }

        System.out.println("------------------------------------------");
        System.out.println("Total Usage          : " + total + " units");
        System.out.println("Integer Division Avg : " + intDivisionAvg + " units (truncated)");
        System.out.printf("Cast Double Average  : %.2f units (int cast: %d)%n", exactAverage, roundedDownAvg);
        System.out.println("Max Usage            : " + max + " units (" + MONTHS[maxMonthIdx] + ")");
        System.out.println("Min Usage            : " + min + " units (" + MONTHS[minMonthIdx] + ")");
        System.out.println("Overall Char Grade   : " + grade);

        // 4. Integer overflow demonstration & fix with long
        int townshipHouses = 1_000_000;
        int overflowedTotal = total * townshipHouses;
        long safeTotal = (long) total * townshipHouses;

        System.out.println("\n=== Overflow Demonstration & long Fix ===");
        System.out.println("Township Houses      : " + townshipHouses);
        System.out.println("32-bit int (overflow): " + overflowedTotal + " units (incorrect wrap-around)");
        System.out.println("64-bit long (fixed)  : " + safeTotal + " units");

        // 5. 2-D array for 3 houses x 12 months
        int[][] houseMonthlyUsage = {
            {120, 145, 180, 260, 340, 410, 465, 430, 310, 220, 160, 135},
            {95,  105, 115, 140, 165, 190, 210, 200, 155, 130, 110, 100},
            {310, 325, 360, 420, 490, 520, 540, 510, 445, 380, 330, 315}
        };

        System.out.println("\n=== 2-D Array Analysis (3 Houses x 12 Months) ===");
        long grandTotalAllHouses = 0L;
        for (int h = 0; h < houseMonthlyUsage.length; h++) {
            int houseTotal = 0;
            int houseMax = houseMonthlyUsage[h][0];
            int houseMin = houseMonthlyUsage[h][0];

            for (int m = 0; m < houseMonthlyUsage[h].length; m++) {
                int u = houseMonthlyUsage[h][m];
                houseTotal += u;
                if (u > houseMax) houseMax = u;
                if (u < houseMin) houseMin = u;
            }

            double houseAvg = (double) houseTotal / houseMonthlyUsage[h].length;
            char houseGrade = gradeForUsage(houseAvg);
            grandTotalAllHouses += houseTotal;

            System.out.printf("House %d -> Total: %4d | Avg: %6.2f | Max: %3d | Min: %3d | Grade: %c%n",
                    (h + 1), houseTotal, houseAvg, houseMax, houseMin, houseGrade);
        }
        System.out.println("Combined 3-House Usage (long): " + grandTotalAllHouses + " units");
    }

    private static char gradeForUsage(double units) {
        return (units <= SLAB_LOW_MAX) ? 'A'
                : (units <= SLAB_MEDIUM_MAX) ? 'B'
                : (units <= SLAB_HIGH_MAX) ? 'C'
                : 'D';
    }

    private static double calculateSlabBill(int units) {
        if (units <= SLAB_LOW_MAX) {
            return units * RATE_SLAB_1;
        }
        if (units <= SLAB_MEDIUM_MAX) {
            return (SLAB_LOW_MAX * RATE_SLAB_1)
                    + ((units - SLAB_LOW_MAX) * RATE_SLAB_2);
        }
        return (SLAB_LOW_MAX * RATE_SLAB_1)
                + ((SLAB_MEDIUM_MAX - SLAB_LOW_MAX) * RATE_SLAB_2)
                + ((units - SLAB_MEDIUM_MAX) * RATE_SLAB_3);
    }
}
