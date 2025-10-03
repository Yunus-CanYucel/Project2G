package se.iths.yunuscan;

public class Book extends Product{
    private String name;
    private String author;
    public Book (int articleNumber, String title, double price, String description){
        super(articleNumber, title, price, description);
        this.author = author;

    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }



    @Override
    public String category() {
        return "Book";
    }
}
