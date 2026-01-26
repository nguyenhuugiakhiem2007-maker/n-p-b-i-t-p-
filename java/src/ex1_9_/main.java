package ex1_9_;

public class main {
    public static void main(String[] args) {
        Ball b1 = new Ball(1.1f, 2.2f, 5, 3.3f, 4.4f);
        System.out.println(b1);
        Ball b2 = new Ball(80.0f, 35.0f, 5, 4.0f, 6.0f);
        System.out.println(b2);
        System.out.println("x is: " + b2.getX());
        System.out.println("y is: " + b2.getY());
        System.out.println("radius is: " + b2.getRadius());
        System.out.println("xDelta is: " + b2.getxDelta());
        System.out.println("yDelta is: " + b2.getyDelta());
        float xMin=0.0f;
        float xMax=100.0f;
        float yMin=0.0f;
        float yMax=50.0f;
        for (int i=0;i<15;i++){
            b2.move();
            System.out.println(b2);
            float xNew = b2.getX();
            float yNew = b2.getY();
            int radius = b2.getRadius();
            System.out.println(b2.getX());
            System.out.println(b2.getY());
            System.out.println(b2.getRadius());
        }

        }}

