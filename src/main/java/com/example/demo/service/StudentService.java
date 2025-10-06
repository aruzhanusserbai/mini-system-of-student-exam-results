package com.example.demo.service;

import com.example.demo.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    private static ArrayList<Student> studentList = new ArrayList<>();
    static Long idCounter = 1L;

    static{
        studentList.add(new Student(idCounter++, "Aruzhan", "Usserbai", 100, "A" ));
        studentList.add(new Student(idCounter++, "Someone", "Someonbaev", 49, "F" ));
        studentList.add(new Student(idCounter++, "Nobody", "Nobodybaev", 79, "B"));
    }

    public ArrayList<Student> getStudentList(){
        return studentList;
    }

    public void addStudent(Student student){
        student.setId(idCounter++);
        if(student.getExam()>89){
            student.setMark("A");
        } else if (74<student.getExam() && student.getExam()<90) {
             student.setMark("B");
        } else if (59<student.getExam() && student.getExam()<75) {
            student.setMark("C");
        } else if (49<student.getExam() && student.getExam()<60) {
            student.setMark("D");
        } else{
            student.setMark("F");
        }

        studentList.add(student);
    }
}
