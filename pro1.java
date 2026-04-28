
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}


class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class pro1 {
    public static void main(String[] args) {

        Animal a1 = new Animal(); // superclass object
        Animal a2 = new Dog();    // superclass reference, subclass object

        a1.sound();   // calls Animal's version
        a2.sound();   // calls Dog's overridden version
    }
}

