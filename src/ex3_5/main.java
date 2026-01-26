package ex3_5;

public class main {
    public static void main(String[] args) {
        
        MyDate d1 = new MyDate(2023, 12, 31);
        System.out.println("Ngay bat dau: " + d1.toString());
        System.out.println("Ngay tiep theo: " + d1.nextDay().toString()); 
        
        
        MyDate d2 = new MyDate(2024, 2, 28);
        System.out.println("\nKiem tra nam nhuan:");
        System.out.println("Hien tai: " + d2.toString());
        System.out.println("Ngay tiep theo: " + d2.nextDay().toString());
        
       
        MyDate d3 = new MyDate(2012, 2, 14);
        System.out.println("\nKiem tra tang thang/nam:");
        System.out.println("Ban dau: " + d3.toString());
        System.out.println("Thang tiep theo: " + d3.nextMonth().toString());
        System.out.println("Nam tiep theo: " + d3.nextYear().toString());
    }
}