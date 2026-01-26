package ex4_1;

public class main {
    public static void main(String[] args) {
        Cylinder c1 = new Cylinder();
        System.out.println("C1: radius=" + c1.getRadius() + ", height=" + c1.getHeight() 
                           + ", color=" + c1.getColor() + ", volume=" + c1.getVolume());

        Cylinder c2 = new Cylinder(2.0, 5.0, "blue");
        System.out.println("C2: radius=" + c2.getRadius() + ", height=" + c2.getHeight() 
                           + ", color=" + c2.getColor() + ", volume=" + c2.getVolume());
        
        System.out.println(c2.toString());
    }
}