package ex4_5;

public class main {
    public static void main(String[] args) {
        Shape s1 = new Shape("blue", false);
        System.out.println(s1.toString());

        Circle c1 = new Circle(5.5, "yellow", true);
        System.out.println(c1.toString());
        System.out.println("Area: " + c1.getArea());

        Rectangle r1 = new Rectangle(2.0, 4.0, "green", false);
        System.out.println(r1.toString());
        System.out.println("Perimeter: " + r1.getPerimeter());

        Square sq1 = new Square(3.0, "pink", true);
        System.out.println(sq1.toString());
        sq1.setSide(5.0);
        System.out.println("New side: " + sq1.getSide());
        System.out.println(sq1.toString());
    }
}
