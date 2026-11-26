// Author: Marcus Wiggs

import java.util.ArrayList;

public class DifferenceArraysArrayLists {
    public static void main(String[] args) {

        // An array has a fixed length of three.
        String[] students = {"James", "Maria", "David"};

        System.out.println("Array students:");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
        System.out.println(" ");

        // Replace an existing element.
        // The length of the array stays the same.
        students[1] = "Sarah";

        System.out.println("Updated array student: "
                + students[1]);
        System.out.println("Array length: "
                + students.length);

        // An ArrayList can grow or shrink.
        ArrayList<String> studentList = new ArrayList<>();

        studentList.add("James");
        studentList.add("Maria");
        studentList.add("David");
        studentList.add("Sarah");

        System.out.println("\nArrayList students:");
        

        for (int i = 0; i < studentList.size(); i++) {
            System.out.println(studentList.get(i));
        }
        System.out.println(" ");

        // Display the size of the ArrayList before removing Maria.
        System.out.println("ArrayList size before removal: " + studentList.size());

        // Removing a student reduces the list size.
        studentList.remove("Maria");

        System.out.println("After removing Maria: "
                + studentList);
        System.out.println("ArrayList size: "
                + studentList.size());
    }
}
