package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String args[]){
        ArrayList<Integer> marks = new ArrayList<Integer>();
        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(88);
        marks.add(92);
        System.out.println("Initial marks: " + marks);
        marks.add(2, 80);
        System.out.println("After inserting 80 at index 2: " + marks);
        marks.set(3, 95);
        System.out.println("After updating index 3 to 95: " + marks);
        marks.remove(1);
        System.out.println("After removing index 1: " + marks);
        marks.remove(Integer.valueOf(88));
        System.out.println("After removing value 88: " + marks);
        System.out.println("Size of list: " + marks.size());
        if (marks.contains(75)) {
            System.out.println("75 exists in the list");
        } else {
            System.out.println("75 does not exist in the list");
        }
        System.out.println("Element at index 2: " + marks.get(2));
        System.out.println("Using normal for loop:");
        for (int i = 0; i < marks.size(); i++) {
            System.out.println(marks.get(i));
        }
        System.out.println("Using enhanced for-each loop:");
        for (int mark : marks) {
            System.out.println(mark);
        }
        marks.clear();
        System.out.println("List after clearing: " + marks);
    }
}