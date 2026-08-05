public class RunApplication {

    public static void main(String[] args) {

        //Create a Sales report
        SalesModel model = new SalesModel();

        model.ShoeBrand = "NIKE";
        model.BrandSales = 100;

        //Creates a PrintSales object and pass the model to it
        PrintSales sales = new PrintSales(model);

        //Calls the Print() method to display the report
        sales.Print();

    }

}