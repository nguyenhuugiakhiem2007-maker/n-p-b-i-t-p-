package ex1_8_;

public class main {
    public static void main(String[] args) {
        Time t1=new Time(01,02,03);
        System.out.println(t1);
        t1.setTime(04,05,06);
        System.out.println(t1);
        System.out.println("Hour: "+t1.getHour());
        System.out.println("minute: "+t1.getMinute());
        System.out.println("second: "+t1.getSecond());
        t1.setTime(23,59,58);
        System.out.println(t1);
        System.out.println(t1.nextSecond());
        System.out.println(t1.nextSecond());
        System.out.println(t1.previousSecond());
        System.out.println(t1.previousSecond());
    }
}
