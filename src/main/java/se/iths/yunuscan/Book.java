package se.iths.yunuscan;


public class Book extends Product{

    private String author;

    public Book (int articleNumber, String title, double price, String description){
        super(articleNumber, title, price, description);
        System.out.println("Enter the author of the book: ");
        this.author = scan.nextLine();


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
