package se.iths.yunuscan;

public class Electronics extends Product{



    public Electronics(int articleNumber, String title, String price, String description) {
        super(articleNumber, title, price, description);
    }



    @Override
    public String category() {
        return "Electronics";
    }
}
