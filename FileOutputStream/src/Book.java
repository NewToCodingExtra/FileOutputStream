
import java.util.Arrays;



public abstract class Book {
    private String title;
    private String author;
    private String[] genres;
    private int pageNum;
    private double price;

    public Book(String t, String a, String[] g, int pn, double p) {
        title = t;
        author = a;
        genres = g;
        pageNum = pn;
        price = p;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    } 
    public String[] getGenres() {
        return genres;
    }
    public int getPageNum() {
        return pageNum;
    }
    public double getPrice() {
        return price;
    }
    public abstract String getDescription();
    @Override
    public String toString() {
        String fPrice = String.format("%.2f", price);
        return "Title: "+title+"\nAuthor: "+author+"\nGenres: "+Arrays.toString(genres)+"\nPage Number: "+pageNum+"\nPrice: "+fPrice;
    }


}
