package ex1_3;

public class Rectangle {
    //instance variables
    private float length;
    private float width;
    //constructor 1
    public Rectangle(){
        length=1.0f;
        width=1.0f;
    }
    //constructor 2
    public Rectangle(float l, float w){
        length=l;
        width=w;
    }
    //getter
    public float getLength() {
        return length;
    }
    public float getWidth() {
        return width;
    }
    public double getArea(){
        return length * width;
    }
    public double getPerimeter(){
        return (length + width) * 2;
    }
    //setter
    public void setLength(float length) {
        this.length = length;
    }
    public void setWidth(float width) {
        this.width = width;
    }
    //tạo chuỗi định dạng
    public String toString() {
        return "Rectangle[" +
                "length=" + length +
                ", width=" + width +
                ']';
    }
}
