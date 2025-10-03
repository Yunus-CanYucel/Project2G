package se.iths.yunuscan;

public class Electronics extends Product{
    private String brand;


    public Electronics(int articleNumber, String title, double price, String description) {
        super(articleNumber, title, price, description);
        System.out.println("Enter the brand of the electronic: ");
        this.brand = scan.nextLine();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }


    //
    @Override
    public String category() {
        return "Electronics";
    }
}
