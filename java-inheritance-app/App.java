// App.java

// Base class (Parent)
class Animal {
    String name;

    // Constructor
    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }
}

// Derived class (Child) — Single Inheritance
class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name); // Call parent constructor
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " the " + breed + " is barking!");
    }
}

public class App {
    public static void main(String[] args) {
        // Create Dog object
        Dog dog = new Dog("Buddy", "Golden Retriever");

        // Call parent class method
        dog.eat();

        // Call child class method
        dog.bark();
    }
}
