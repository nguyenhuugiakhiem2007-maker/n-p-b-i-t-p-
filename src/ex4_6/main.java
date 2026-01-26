package ex4_6;

public class main {
    public static void main(String[] args) {
        Animal a1 = new Animal("Generic Animal");
        System.out.println(a1.toString());

        Mammal m1 = new Mammal("Generic Mammal");
        System.out.println(m1.toString());

        Cat c1 = new Cat("Kitty");
        System.out.println(c1.toString());
        c1.greets();

        Dog d1 = new Dog("Rex");
        Dog d2 = new Dog("Lucky");
        System.out.println(d1.toString());
        
        d1.greets();
        d1.greets(d2);
    }
}
