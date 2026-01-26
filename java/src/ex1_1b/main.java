package ex1_1b;

public class main {
    public static void main(String[]args){
        //tạo đối tượng 1
        Circle c1=new Circle();
    System.out.println(c1);
    System.out.println("radius:"+c1.getRadius()+" color:"+c1.getColor()+" Area:"+c1.getArea());
        //tạo đối tượng 2
         Circle c2=new Circle();
         c2.setRadius(2.0);
         c2.setColor("green");
    System.out.println(c2);
    System.out.println("radius:"+c2.getRadius()+" color:"+c2.getColor()+" Area:"+c2.getArea());
        //tạo đối tượng 3
        Circle c3=new Circle();
        c3.setRadius(3.0);
        c3.setColor("yellow");
    System.out.println(c3);
    System.out.println("radius:"+c3.getRadius()+" color:"+c3.getColor()+" Area:"+c3.getArea());
    }
}
