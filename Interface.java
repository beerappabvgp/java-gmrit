interface Runnable {
    void run();
}

interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

class Dog implements Runnable, Swimmable {
    String name;

    Dog(String name) {
        this.name = name;
    } 

    @Override
    public void run() {
        System.out.println(name + " the Dog is running on the ground ...");
    }

    @Override 
    public void swim() {
        System.out.println(name + "the dog is swimming in the lake...");
    }

}


class Eagle implements Flyable, Runnable {
    String name; 
    Eagle(String name) {
        this.name = name;
    }

    @Override 
    public void run() {
        System.out.println(name + "the Eagle is running on the ground .... ");
    }

    @Override
    public void fly() {
        System.out.println(name + " the eagle is flying in the sky....");
    }
}


class Fish implements Swimmable {
    String name;
    Fish(String name) {
        this.name = name;
    }

    @Override 
    public void swim() {
        System.out.println(name + " the fish is swimming in the ocean ...");
    }
}


public class Interface {
   public static void main(String[] args) {
        Dog dog = new Dog("Kia");
        Eagle eagle = new Eagle("sky");
        Fish fish = new Fish("star");

        System.out.println("individual actions ... ");

        dog.run();
        dog.swim();

        System.out.println();

        eagle.run();
        eagle.fly();

        System.out.println();
        fish.swim();
    }
}