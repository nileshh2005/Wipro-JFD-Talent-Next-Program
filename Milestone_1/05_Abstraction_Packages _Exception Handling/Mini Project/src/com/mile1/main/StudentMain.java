package com.mile1.main;

import com.mile1.bean.Student;
import com.mile1.exception.NullMarksArrayException;
import com.mile1.exception.NullNameException;
import com.mile1.exception.NullStudentObjectException;
import com.mile1.service.StudentReport;
import com.mile1.service.StudentService;

public class StudentMain {

    static Student[] data = new Student[4];

    public StudentMain() {
        for (int i = 0; i < data.length; i++) {
            data[i] = new Student();
        }

        data[0] = new Student("Sekar", new int[]{85, 75, 95});
        data[1] = new Student(null,    new int[]{11, 22, 33});
        data[2] = null;
        data[3] = new Student("Manoj", null);
    }

    public static void main(String[] args) {

        new StudentMain();

        StudentReport studentReport = new StudentReport();
        StudentService studentService = new StudentService();

        System.out.println("========== Validation & Grade Report ==========");

        for (int i = 0; i < data.length; i++) {
            System.out.println("\n--- Student[" + i + "] ---");
            try {
                String status = studentReport.validate(data[i]);

                if ("VALID".equals(status)) {
                    String grade = studentReport.findGrades(data[i]);
                    System.out.println("Name  : " + data[i].getName());
                    System.out.println("Grade : " + grade);
                }

            } catch (NullStudentObjectException | NullNameException | NullMarksArrayException e) {
                e.printStackTrace();
                System.out.println("Validation Error: " + e);
            }
        }

        System.out.println("\n========== Counting Summary ==========");

        int nullMarksCount = studentService.findNumberOfNullMarksArray(data);
        System.out.println("Number of objects with null Marks Array : " + nullMarksCount);

        int nullNameCount = studentService.findNumberOfNullName(data);
        System.out.println("Number of objects with null Name        : " + nullNameCount);

        int nullObjectCount = studentService.findNumberOfNullObjects(data);
        System.out.println("Number of null Student Objects          : " + nullObjectCount);
    }
}
