package PACKAGE_NAME;

public class PrintProduct extends Product{

        public PrintProduct(Product product) {
            super(Product);
        }

        public void Print() {
            System.out.println("PRODUCT SALES REPORT - 2026");
            System.out.println("*******************************************");
            System.out.println("TOTAL PRODUCT SALES: " + getTotalProductsSold());
            System.out.println("AVERAGE PRODUCT SALES: " + getAverageProductsSold());
            System.out.println("MOST POPULAR PRODUCT: " + getMostPopularProduct());
        }
}
