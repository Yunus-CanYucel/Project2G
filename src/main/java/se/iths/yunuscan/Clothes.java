package se.iths.yunuscan;

public class Clothes extends Product {


    public Clothes (int articleNumber, String title, String price, String description) {
        super(articleNumber, title, price, description);

    }


    @Override
    public String category() {

        return "Clothes";
    }
}
