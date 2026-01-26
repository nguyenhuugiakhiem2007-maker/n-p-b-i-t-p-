package ex1_4;

public class Employee {
    //instance variable
    private int id;
    private String firstName;
    private String lastName;
    private int salary;
    //constructor 1
    public Employee(int id, String firstName, String lastName, int salary){
    this.id=id;
    this.firstName=firstName;
    this.lastName=lastName;
    this.salary=salary;
    }
    //getter
    public int getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getName(){
        return firstName+" "+lastName;
    }
    public int getSalary() {
        return salary;
    }
    //tiền lương 1 năm
    public int getAnnualSalary(){
        return salary * 12;
    }
    //setter
    public void setSalary(int salary) {
        this.salary = salary;
    }
    //tiền lương mới tăng
    public int raiseSalary(int percent){
    return salary+(salary* percent/100);
    }
    //tạo chuỗi định dạng
    @Override
    public String toString() {
        return "Employee["+"id="+id+",name="+firstName+" "+lastName+",salary="+salary+"]";
    }
}
