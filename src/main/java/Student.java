package org.example;

public class Student extends org.example.Person {
    String courseName;

   void printStudentInfo() {
        printInfo();
        System.out.println("კურსის სახელი: " + courseName);
    }
}
