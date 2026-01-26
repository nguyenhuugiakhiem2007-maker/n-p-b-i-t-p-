package ex1_1b;

public class Circle {
    //instance variables
    private double radius;
    private String color;
    //constructor 1
    public Circle(){
        radius=1.0;
        color="red";
    }
    //constructor 2
    public Circle(double radius){
    }
    //constructor 3
    public Circle(double radius, String color){
    }
    //getter
    public double getRadius() {
        return radius;
    }
    public String getColor() {
        return color;
    }
    //setter
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public void setColor(String color) {
        this.color = color;
    }
    //tạo chuỗi định dạng
    @Override
    public String toString() {
        return "Circle[" +
                "radius=" + radius +
                ", color='" + color + "'"+
                ']';
    }

    public double getArea() {
        return Math.PI* radius * radius;
    }

}

