package com.StudentManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagementSystem.entity.Student;
import com.StudentManagementSystem.repository.StudentRepository;
import com.StudentManagementSystem.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public boolean saveStudent(Student student) {

        // 🔒 Duplicate email check
        if (repository.existsByEmail(student.getEmail())) {
            return false; // duplicate found
        }

        repository.save(student);
        return true; // saved successfully
    }

	@Override
	public Student getById(int id) {
		
		return repository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		
	    repository.deleteById(id);
		
	}

	@Override
	public List<Student> searchStudents(String keyword) {
		if(keyword == null || keyword.isEmpty() )
		{
			return repository.findAll();
		}
		return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, keyword);
		
	}
}
