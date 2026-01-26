package ex4_4;

public class main {
    public static void main(String[] args) {
        Point p1 = new Point(1.1f, 2.2f);
        System.out.println("Point: " + p1.toString());

        MovablePoint mp1 = new MovablePoint(1.0f, 1.0f, 0.5f, 0.5f);
        System.out.println("Before move: " + mp1.toString());
        
        mp1.move();
        System.out.println("After move 1: " + mp1.toString());
        
        mp1.setSpeed(2.0f, 2.0f);
        mp1.move();
        System.out.println("After move 2: " + mp1.toString());
    }
}