import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * This class asks the user for the file name,
 * checks if it exists, then runs the sales analysis.
 *
 * @author Wanhong He (@whe001@student.sdccd.edu)
 * @version v1.0
 * @since 11/23/2025
 */
public class SalesAnalysisDemo {

    /**
     * Main method. Gets file name from user,
     * makes sure it exists, and runs SalesAnalysis.
     *
     * @param args not used
     * @throws IOException if file cannot be read
     */
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the SalesData.txt file: ");
        String fileName = keyboard.nextLine();

        File inputFile = new File(fileName);

        // keep asking until file is valid
        while (!inputFile.exists()) {
            System.out.println("File not found. Please try again.");
            System.out.print("Enter the path to the SalesData.txt file: ");
            fileName = keyboard.nextLine();
            inputFile = new File(fileName);
        }

        SalesAnalysis analysis = new SalesAnalysis(fileName);
        analysis.processFile();
        analysis.writeOutput();

        keyboard.close();
    }
}

