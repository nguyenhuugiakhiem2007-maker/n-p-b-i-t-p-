package ex2_2_;
import java.util.Arrays;

public class book {
    private String name;
    private Author[] authors;
    private double price;
    private int qty = 0;

    public book(String name, Author[] authors, double price) {
        this.name = name;
        this.authors = authors;
        this.price = price;
    }

    public book(String name, Author[] authors, double price, int qty) {
        this.name = name;
        this.authors = authors;
        this.price = price;
        this.qty = qty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public void setAuthors(Author[] authors) {
        this.authors = authors;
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

    @Override
    public String toString() {
        return "book[" +
                "name=" + name +
                ",authors={" + Arrays.toString(authors) +
                "},price=" + price +
                ",qty=" + qty +
                ']';

    }
    public String getAuthorNames(){
        String a="";
        for (int i=0;i<authors.length;i++){
            Author a1= authors[i];
            System.out.println("số thứ tự: "+(i+1));
            System.out.println("tên tác giả cần thêm: "+a1.getName());
            System.out.println("tên tác giả trước khi thêm: "+a);
            a+=a1.getName() + ",";
            System.out.println("tên tác giả sau khi thêm: "+a);
            System.out.println("------------");
        }
        return a;
    }
}





