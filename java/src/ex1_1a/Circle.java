package ex1_1a;

public class Circle {
    //ínstance variables
    private double radius;
    private String color;
    //constructor 1
    public Circle(){
        radius=1.0;
        color="red";
    }
    //constructor 2
    public Circle(double r){
        radius=r;
        color="red";
    }
    //getter
    public double getRadius() {
        return radius;
    }
    public double getArea(){
        return Math.PI*radius*radius;
    }
}
