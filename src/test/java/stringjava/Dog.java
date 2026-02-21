package stringjava;

class Animal{
    void eat() {
        System.out.println("Animal eats food");
    }
}

public class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {

        Dog d = new Dog();   // ✅ create Dog object
        d.eat();             // inherited method
        d.bark();            // own method
    }
}
