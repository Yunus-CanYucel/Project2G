package se.iths.yunuscan;


public class Book extends Product{


    public Book (int articleNumber, String title, String price, String description){
        super(articleNumber, title, price, description);


    }


    @Override
    public String category() {
        return "Book";
    }
}
