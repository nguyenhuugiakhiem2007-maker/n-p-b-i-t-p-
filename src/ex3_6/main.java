package ex3_6;

public class main {
    public static void main(String[] args) {
        Ball ball = new Ball(1.1f, 2.2f, 10, 5, 45);
        
        System.out.println(ball.toString());

        ball.move();
        System.out.println("After move: " + ball.toString());

        ball.reflectHorizontal();
        ball.move();
        System.out.println("After reflect horizontal and move: " + ball.toString());

        ball.reflectVertical();
        ball.move();
        System.out.println("After reflect vertical and move: " + ball.toString());
        
        ball.setX(10.0f);
        ball.setY(20.0f);
        System.out.println("Manual set position: " + ball.toString());
    }
}