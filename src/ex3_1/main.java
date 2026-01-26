package ex3_1;

public class main {
    public static void main(String[] args) {
        MyComplex c1 = new MyComplex(1.1, 2.2);
        MyComplex c2 = new MyComplex();
        c2.setValue(3.3, 4.4);
        System.out.println("Số phức 1: " + c1);
        System.out.println("Số phức 2: " + c2);
        System.out.println(c1 + " là số thực? " + c1.isReal());
        System.out.println(c1 + " là số ảo? " + c1.isImaginary());
        MyComplex c3 = c1.addNew(c2);
        System.out.println(c1 + " + " + c2 + " = " + c3);
        System.out.println("Sau khi addNew, c1 vẫn là: " + c1);
        c1.add(c2);
        System.out.println("Sau khi c1.add(c2), c1 trở thành: " + c1);
        System.out.println("Số phức liên hợp của c2: " + c2.conjugate());
    }
}