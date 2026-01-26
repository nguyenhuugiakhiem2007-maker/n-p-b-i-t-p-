package ex3_4;

public class main {
    public static void main(String[] args) {
        MyTime t = new MyTime(23, 59, 59);
        System.out.println("Start: " + t);
        System.out.println("Next: " + t.nextSecond());
        System.out.println("Prev: " + t.previousSecond());
    }
}