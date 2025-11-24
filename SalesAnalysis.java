import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * This program reads sales numbers from a file, totals each week,
 * and prints weekly and monthly results.
 *
 * @author Wanhong He (@whe001@student.sdccd.edu)
 * @version v1.0
 * @since 11/23/2025
 */
public class SalesAnalysis {

    public static final int WEEKS_IN_MONTH = 4;

    private double[] weeklyNumber;
    private String inputFile;
    private int lineNumber = 0;

    /**
     * Constructor: sets the file name and creates the weekly array.
     *
     * @param inFileName the file name the user typed
     */
    public SalesAnalysis(String inFileName) {
        inputFile = inFileName;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }

    /**
     * Reads the file line by line. Every line has 7 daily numbers.
     * Splits the line, and sends the array to setArrayElement().
     *
     * @throws IOException if the file can't be opened
     */
    public void processFile() throws IOException {
        File file = new File(inputFile);
        Scanner inFile = new Scanner(file);

        while (inFile.hasNextLine()) {
            String line = inFile.nextLine();
            String[] parts = line.split(",");
            setArrayElement(parts);
        }

        inFile.close();
    }

    /**
     * Takes one week's numbers (as Strings), turns them into
     * doubles, adds them up, and stores the total in weeklyNumber.
     *
     * @param inArray 7 daily sales for one week
     */
    private void setArrayElement(String[] inArray) {
        double total = 0.0;

        for (String value : inArray) {
            total += Double.parseDouble(value);
        }

        if (lineNumber < weeklyNumber.length) {
            weeklyNumber[lineNumber] = total;
            lineNumber++;
        }
    }

    /**
     * Prints weekly totals and weekly daily averages.
     * Also prints totals for all weeks and which
     * week is highest and lowest.
     *
     * @return void
     */
    public void writeOutput() {
        double totalSales = 0.0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyNumber.length; i++) {
            double weeklySales = weeklyNumber[i];
            totalSales += weeklySales;

            if (weeklySales < min) {
                min = weeklySales;
                minWeek = i;
            }

            if (weeklySales > max) {
                max = weeklySales;
                maxWeek = i;
            }

            double dailyAverage = weeklySales / 7.0;
            int weekNumber = i + 1;

            System.out.printf("Week%d Info%n", weekNumber);
            System.out.printf("Total Sales: $%,.2f%n", weeklySales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", dailyAverage);
        }

        double avgWeekly = totalSales / WEEKS_IN_MONTH;

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", avgWeekly);

        System.out.printf("Week%d had the highest amount of sales%n", maxWeek + 1);
        System.out.printf("Week%d had the lowest amount of sales%n", minWeek + 1);
    }
}
