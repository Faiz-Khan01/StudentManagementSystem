package com.StudentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.StudentManagementSystem.entity.Student;
import com.StudentManagementSystem.service.StudentService;


@Controller
public class MyController {
  
	@Autowired
	private StudentService service;
	
	@GetMapping("/home")
	public String home()
	{
		return "home";
		
	}	
	
//	@GetMapping("/students")
//	public String getAllStudent(Model model) 
//	{
//	    model.addAttribute("students", service.getAllStudents());
//	    return "students";        
//	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model)
	{
		Student student = new Student();
		model.addAttribute("student",student);
		return "create-student";
		
	}
	
    @PostMapping("/students")
    public String saveStudent(
            @ModelAttribute("student") Student student,
            RedirectAttributes redirectAttributes) {

        try {
            service.saveStudent(student);
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Student added successfully!"
            );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Due to some error, student was not added!"
            );
        }

        return "redirect:/students";
    }
    
    
    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable int id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "edit_student"; 
    }
    
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id,
                                @ModelAttribute("student") Student student) {

        Student existingStudent = service.getById(id);
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());

        service.saveStudent(existingStudent);
        return "redirect:/students";
    }

    
    @GetMapping("/students/delete/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/students";
    }
    
    
    @GetMapping("/students")
    public String listStudents(Model model) {
        // This handles showing all students
        List<Student> studentList = service.getAllStudents();
        model.addAttribute("students", studentList);
        return "students";
    }

    @GetMapping("/students/search") 
    public String searchStudentRecords(@RequestParam("keyword") String keyword, Model model) {
        List<Student> studentList = service.searchStudents(keyword);
        model.addAttribute("students", studentList);
        model.addAttribute("keyword", keyword); 
        return "students";
    }
  
    @GetMapping("/login")
    public String login() {
        return "login"; 
    }

}