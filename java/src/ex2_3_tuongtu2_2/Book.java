package ex2_3_tuongtu2_2;
import java.util.Arrays;

public class Book {
    private String isbn;
    private String name;
    private Author[] authors;
    private double price;
    private int qty = 0;

    public Book(String isbn, String name, Author[] authors, double price) {
        this.isbn = isbn;
        this.name = name;
        this.authors = authors;
        this.price = price;
    }

    public Book(String isbn, String name, Author[] authors, double price, int qty) {
        this.isbn = isbn;
        this.name = name;
        this.authors = authors;
        this.price = price;
        this.qty = qty;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getName() {
        return name;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getAuthorName() {
        String a = "";
        for (int i = 0; i < authors.length; i++) {
            Author b = authors[i];
            System.out.println("tác giả thứ: " + (i + 1));
            System.out.println("tác giả cần thêm: " + b.getName());
            System.out.println("List trước khi thêm: " + a);
            a += b.getName()+ ", ";
            System.out.println("List sau khi thêm: " + a);
            System.out.println("-------------------");
        }
        return a;
    }

    @Override
    public String toString() {
        return "Book[" +
                "isbn=" + isbn +
                ", name=" + name +
                ", " + Arrays.toString(authors) +
                ", price=" + price +
                ", qty=" + qty +
                "]";
    }
}