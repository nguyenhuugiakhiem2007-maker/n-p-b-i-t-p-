package ex2_3_tuongtu2_2;

public class main {
    public static void main(String[] args) {
        Author[] a1=new Author[2];
        a1[0]=new Author("Nguyen Van A","A@gmail.com");
        a1[1]=new Author("Nguyen Van B","B@gmail.com");

        Book b1=new Book("12345","Lap trinh Java",a1,500,100);
        System.out.println(b1);
        System.out.println(b1.getAuthorName());
        System.out.println("-------------------");



    }
}