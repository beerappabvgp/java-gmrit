package com.school.model;


// -- shop 
//    -- src
//       -- com 
//          -- school
//             -- model
//                -- Student.java



public class Student {
    String name;

    public Student(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name is : " + this.name);
    }
}