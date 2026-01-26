package ex1_2;

public class Circle {
    private double radius;
    //instance variables
    public Circle(){
        radius=1.0;
    }
    public Circle(double r){
        radius=r;
    }
    //getter
    public double getRadius() {
        return radius;
    }
    public double getArea(){
        return Math.PI*radius*radius;
    }
    public double getCircumference(){
        return 2*Math.PI*radius;
    }
    //setter
    public void setRadius(double radius) {
        this.radius = radius;
    }
    //tạo chuỗi định dạng
    @Override
    public String toString(){
        return "Circle["+"radius="+radius+"]";
    }
}
