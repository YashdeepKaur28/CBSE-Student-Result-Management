package com.appsquadz;

import java.util.List;

public interface StudentDao {
    void addStudent(Student s);
    int  deleteStudent(int id);      
    int  updateStudent(Student s);   
    Student getStudent(int id);      
    List<Student> listStudents();
}