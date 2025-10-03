package se.iths.yunuscan;

public class Clothes extends Product {
    private String size;
    private String brand;
    private String type; // e.g., T-shirt, Jeans, Jacket

    public Clothes (int articleNumber, String title, double price, String description) {
        super(articleNumber, title, price, description);
        System.out.println("Size choose either XS,S,M,L,XL: ");
        this.size = scan.nextLine();
        while (!size.equals("XS") && !size.equals("S") && !size.equals("M") && !size.equals("L") && !size.equals("XL")) {
            System.out.println("Invalid size. Please enter either XS, S, M, L, or XL.");
            this.size = scan.nextLine();
        }
        this.type = title; // title represents the type of clothing

        System.out.println("Enter the brand of the clothes: ");
        this.brand = scan.nextLine();
    }

    //Getters
    public String getSize() {
        return size;
    }
    public String getType() {
        return type;
    }
    public String getBrand() {
        return brand;
    }
    //Setters
    public void setSize(String Size) {
        size = Size;
    }
    public void setType(String Type) {
        type = Type;
    }
    public void setBrand(String Brand) {
        brand = Brand;
    }
    @Override
    public String category() {
        return "Clothes";
    }
}
