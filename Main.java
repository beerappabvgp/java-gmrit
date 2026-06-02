class Student {
    // instance variables
    String name;
    int rollNumber;
    String email;

    // static variables
    static int numberOfEyes = 2;

    // constructor
    Student(String name, int rollNumber, String email){
        this.name = name;
        this.email = email;
        this.rollNumber = rollNumber;
    }

    // methods 
    void display() {
        System.out.println("Name is : " + this.name);
        System.out.println("Roll Number is : " + this.rollNumber);
        System.out.println("Email is : " + this.email);
        System.out.println("==============================================");
    }

    // static method 
    static void study() {
        System.out.println("Student is studying ... ");
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ganesha", 8657, "Ganesha@gmail.com");
        Student s2 = new Student("Shiva", 7689, "Shiva@gmail.com");
        // System.out.println("s1.name = " + s1.name);
        // System.out.println
        s1.display();
        s2.display();
        System.out.println("s1.numberOEyes: " + s1.numberOfEyes);
        System.out.println("s2.numberOfEyes: " + s2.numberOfEyes);
        System.out.println("numberOfEyes via class name: " + Student.numberOfEyes);
        // calling static method
        Student.study();
    }
}