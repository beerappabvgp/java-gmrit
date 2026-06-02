class Animal {
    String name;

    Animal (String name) {
        this.name = name;
    }

    void speak() {
        System.out.println(name + "makes a sound..");
    }

    void eat() {
        System.out.println(name + " eats food");
    }

    void eat(String food) {
        System.out.println(name + " eats " + food);
    }

    void eat(String food, int times) {
        System.out.println(name + " eats " + food + " " + times + "times");
    }
}


class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void speak() {
        System.out.println(name + " says Woof!!");
    }
}


class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void speak() {
        System.out.println(name + " says Meow!");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        // method overloading
        Dog dog = new Dog("Kia");
        dog.eat();
        dog.eat("Bone");
        dog.eat("Bone ", 3);


        // method overriding

        System.out.println("==================================");
        Animal d = new Dog("Kia");
        Animal c = new Cat("ram");
        d.speak();
        c.speak();
    }
}