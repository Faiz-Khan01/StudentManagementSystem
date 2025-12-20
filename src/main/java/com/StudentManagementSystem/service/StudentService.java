package com.StudentManagementSystem.service;

import java.util.List;
import com.StudentManagementSystem.entity.Student;

public interface StudentService 
{

    List<Student> getAllStudents();

    boolean saveStudent(Student student);   
    
    // Method for update 
    public Student getById(int id);
    
    // Method for delete
    public void deleteById(int id);
    
    // New method for search
    List<Student> searchStudents(String keyword);
}
