package se.iths.yunuscan;


import java.util.Scanner;

//abstract class determines what products should have
public abstract class Product {
    //felts or Variables
    private int ArticleNumber;
    private String Title;
    private String Price;
    private String Description;
    public Scanner scan = new Scanner(System.in);

    public Product(int articleNumber, String title, String price, String description) {
        this.ArticleNumber = articleNumber;
        this.Title = title;
        this.Price = "$"+ price;
        this.Description = description;
    }

    //getters
    public int getArticleNumber() {
        return ArticleNumber;
    }
    public String getTitle() {
        return Title;
    }
    public String getPrice() {
        return Price;
    }
    public String getDescription() {
        return Description;
    }

    //setters
    public void setArticleNumber(int articleNumber) {
        this.ArticleNumber = articleNumber;
    }
    public void setTitle(String title) {
        this.Title = title;
    }
    public void setPrice(double price) {
        this.Price = "$"+ price;
    }
    public void setDescription(String description) {
        this.Description = description;
    }
    //subclasses must implement this method
    public abstract String category();


}
