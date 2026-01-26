package ex4_2;

public class main {
    public static void main(String[] args) {
        Student s1 = new Student("Nguyen Van A", "Hanoi", "IT", 2023, 5000.0);
        System.out.println(s1.toString());

        s1.setAddress("Da Nang");
        s1.setYear(2024);
        System.out.println("After update: " + s1.toString());

        Staff st1 = new Staff("Tran Thi B", "HCM City", "High School", 1500.0);
        System.out.println(st1.toString());

        st1.setPay(1800.0);
        System.out.println("Updated pay: " + st1.getPay());
    }
}