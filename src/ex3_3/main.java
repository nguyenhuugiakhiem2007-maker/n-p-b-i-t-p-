package ex3_3;

public class main {
    public static void main(String[] args) {
        MyPolynomial p1 = new MyPolynomial(1.1, 2.2, 3.3);
        MyPolynomial p2 = new MyPolynomial(1.0, 1.0);
        
        System.out.println("P1: " + p1.toString());
        System.out.println("P2: " + p2.toString());
        System.out.println("Evaluate P1 (x=2): " + p1.evaluate(2));
        
        p1.add(p2);
        System.out.println("P1 after add P2: " + p1.toString());
        
        p1.multiply(p2);
        System.out.println("P1 after multiply P2: " + p1.toString());
    }
}