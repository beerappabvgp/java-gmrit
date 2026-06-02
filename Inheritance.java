class Person {
    String name;
    int age;
    String email;

    Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    void greet() {
        System.out.println("Hi, I am" + this.name);
    }

    void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println(" Age: " + this.age);
        System.out.println("Email : " + this.email);
    }
    

}

class Student extends Person {
    int rollNumber;
    int marks;
    String department;

    Student(String name, int age, String email, int rollNumber, int marks, String department) {
        super(name, age, email);
        this.rollNumber = rollNumber;
        this.marks = marks;
        this.department = department;
    }

    String calculateGrade() {
        if (this.marks >= 90) {
            return "A";
        } else if (this.marks >= 75) { 
            return "B";
        } else if (this.marks >= 60) {
            return "C";
        } else if (this.marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    void displayInfo() {
        super.displayInfo();
        System.out.println("Role: Student");
        System.out.println("Dept: " + this.department);
        System.out.println("Marks: " + this.marks);
        System.out.println("Roll number: " + this.rollNumber);
        System.out.println("Grade: " + calculateGrade());
    }

}


public class Inheritance {
    public static void main(String[] args) {
        Student s1 = new Student("Ganesha", 20, "ganesha@gmail.com", 765, 100, "CSE");
        Student s2 = new Student("Shiva", 20, "shiva@gmail.com", 765, 100, "AI/ML");
        s1.displayInfo();
        System.out.println("==========================");
        s2.displayInfo();
    }
}