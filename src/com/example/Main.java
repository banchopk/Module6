package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        // Add 10 students
        students.add(new Student(17, "Joe", "Montana"));
        students.add(new Student(3, "Austin", "Texas"));
        students.add(new Student(25, "Olivia", "Nevada"));
        students.add(new Student(11, "Noah", "Florida"));
        students.add(new Student(8, "Emma", "Arizona"));
        students.add(new Student(19, "Ava", "Oregon"));
        students.add(new Student(2, "Elijah", "Utah"));
        students.add(new Student(30, "Sophia", "Colorado"));
        students.add(new Student(14, "Madison", "Washington"));
        students.add(new Student(6, "Ben", "California"));

        System.out.println("Starting List:");
        printList(students);

        // Sort by Name
        SelectionSort.sort(students, new SortName());
        System.out.println("\nSorted Names:");
        printList(students);

        // Sort by Roll Number
        SelectionSort.sort(students, new SortRollNo());
        System.out.println("\nSorted Rolls#:");
        printList(students);
    }

    public static void printList(ArrayList<Student> list) {
        for (Student s : list) {
            System.out.println(s);
        }
    }
}