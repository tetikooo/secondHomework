package org.example;

import org.example.Student;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Etuna";
        student.age = 31;
        student.courseName = " Web/Api ავტომატიზაციის კურსი";
        student.printStudentInfo();
        student.printInfo();

    }
}