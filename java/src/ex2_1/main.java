package ex2_1;

public class main {
    public static void main(String[] args) {
       Author a1=new Author("Nguyen Huu Gia Khiem","khiemnhg.25as@vku.udn.vn",'m');
       System.out.println(a1);
        System.out.println("name is: "+a1.getName());
        System.out.println("email is: "+a1.getEmail());
        System.out.println("gender is: "+a1.getGender());
        book b1=new book("sachLuat",a1,26.8,6);
        System.out.println(b1);
        System.out.println("name is: "+b1.getName());
        System.out.println(b1.getAuthor());
        System.out.println("price is: "+b1.getPrice());
        System.out.println("qty is: "+b1.getQty());
        System.out.println("gender is: "+b1.getAuthor().getGender());


    }
}
