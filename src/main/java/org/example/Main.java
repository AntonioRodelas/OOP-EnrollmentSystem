package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student p = new Student();
        p.setStudentName("Jr");
        p.setStudentID("09034542335");
        p.setProgram("BSIT");

        Course c = new Course();
        c.setCourseID("Integrative Programming");
        c.setProgram("BSIT/CS");
        c.setCourseName("INTEPROG");

        System.out.println("Student ID: " + p.getStudentID());
        System.out.println("Student Name: " + p.getStudentName());
        System.out.println("Program: " + p.getProgram());
        System.out.println("Course ID: " + c.getCourseID());
        System.out.println("Course Name: " + c.getCourseName());
        System.out.println("Program: " + c.getProgram());



        }
    }
