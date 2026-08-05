public abstract class Sales implements ISales {

    //Protected variables can be accessed by subclasses
    protected String ShoeBrand;
    protected int BrandSales;

    // Constructor
    public Sales(SalesModel model) {
        ShoeBrand = model.ShoeBrand;
        BrandSales = model.BrandSales;
    }

    //Returns the shoe brand
    @Override
    public String GetShoeBrand() {
        return ShoeBrand;
    }

    //returns the sales amount
    @Override
    public int GetBrandSales() {
        return BrandSales;
    }

    // Abstract method
    public abstract void Print();
}