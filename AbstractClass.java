abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating food");
    }

    void sleep() {
        System.out.println(name + " is sleeping");
    }

    abstract void sound();
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says: Woof Woof ...");
    }

    void fetch() {
        System.out.println(name + " is fetching the ball....");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says: Meow Meow....");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        System.out.println("==============");

        Dog dog = new Dog("Kia");
        Cat cat = new Cat("kitty");

        System.out.println("common behavior: ");
        dog.eat();
        cat.eat();

        System.out.println();

        dog.sleep();
        cat.sleep();

        // sound

        System.out.println("Animal own sound");

        dog.sound();
        cat.sound();
    }
}
