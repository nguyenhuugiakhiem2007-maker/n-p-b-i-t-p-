package ex3_2;

public class main {
    public static void main(String[] args) {
        MyPolynomial p1 = new MyPolynomial(1.1, 2.2, 3.3);
        double[] coeffs = {1.0, 2.0, 3.0};
        MyPolynomial p2 = new MyPolynomial(coeffs);
        System.out.println("Đa thức p1: " + p1.toString());
        System.out.println("Bậc của p1: " + p1.getDegree());
        double x = 2.0;
        System.out.println("Giá trị p1 tại x = " + x + " là: " + p1.evaluate(x));
        p1.add(p2);
        System.out.println("p1 sau khi cộng p2: " + p1.toString());
        MyPolynomial p3 = new MyPolynomial(1, 1);
        MyPolynomial p4 = new MyPolynomial(1, 1); 
        p3.multiply(p4); 
        System.out.println("(1+x) * (1+x) = " + p3.toString());
    }
}