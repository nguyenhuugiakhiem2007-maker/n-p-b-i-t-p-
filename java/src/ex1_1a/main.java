package ex1_1a;

public class main {
    public static void main(String[]args){
        //tạo đối tượng 1
    Circle c1=new Circle();
    System.out.println("the Circle has radius of "+ c1.getRadius()+" and the Area is "+ c1.getArea());
        //tạo đối tượng 2
    Circle c2=new Circle(2.0);
    System.out.println("the Circle has radius of "+ c2.getRadius()+" and the Area is "+ c2.getArea());
    }
}
