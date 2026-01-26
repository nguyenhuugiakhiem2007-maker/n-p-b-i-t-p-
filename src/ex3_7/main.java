package ex3_7;

public class main {
    public static void main(String[] args) {
        Ball ball = new Ball(10.0f, 10.0f, 0.0f);
        Player player = new Player(7, 5.0f, 5.0f);

        System.out.println("Ball: " + ball.toString());
        System.out.println("Player is near? " + player.near(ball));

        player.move(4.0f, 4.0f);
        System.out.println("After move, near? " + player.near(ball));
        
        player.kick(ball);
        System.out.println("Ball after kick: " + ball.toString());
    }
}