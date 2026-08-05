public class PrintSales extends Sales {

    // Constructor for Sales Class
    public PrintSales(SalesModel model) {
        super(model);
    }

    //This method prints the report
    @Override
    public void Print() {

        System.out.println("***********************");
        System.out.println("SHOE SALES PRINTOUT");
        System.out.println("***********************");

        System.out.println("SHOE BRAND: " + GetShoeBrand());
        System.out.println("SHOE BRAND SALES: " + GetBrandSales());

        System.out.println("***********************");
    }

}