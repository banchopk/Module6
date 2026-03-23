package com.example;

import java.util.Comparator;

public class SortRollNo implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.getRollno() - s2.getRollno();
    }
}