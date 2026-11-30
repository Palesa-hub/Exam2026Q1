import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // One-dimensional array storing product names
        String[] productNames = {
                "Cozy Nights Monarch",
                "Restonic Barbados",
                "Sealy Phuket"
        };

        // Two-dimensional array storing monthly sales
        int[][] sales = new int[3][3];

        // Enter sales information
        for (int row = 0; row < productNames.length; row++) {

            for (int col = 0; col < sales[row].length; col++) {

                System.out.print("Enter number of sales for month "
                        + (col + 1) + " for "
                        + productNames[row] + " mattress: ");

                sales[row][col] = input.nextInt();

            }

            System.out.println();

        }

        // Create ProductSales object
        ProductSales productSales =
                new ProductSales(productNames, sales);

        // Create PrintProduct object
        PrintProduct printer = new PrintProduct();

        // Print sales report
        printer.PrintReport(productSales);

        input.close();

    }

}
