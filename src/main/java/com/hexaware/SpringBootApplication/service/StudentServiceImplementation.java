package com.hexaware.SpringBootApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexaware.SpringBootApplication.entity.Student;
import com.hexaware.SpringBootApplication.repository.DepartmentRepository;
import com.hexaware.SpringBootApplication.repository.StudentRepository;

@Service
public class StudentServiceImplementation implements StudentService {

	private StudentRepository studentRepo;
	public StudentServiceImplementation(StudentRepository studentRepo, DepartmentRepository deptRepo) {
		super();
		this.studentRepo = studentRepo;
		this.deptRepo = deptRepo;
	}



	private DepartmentRepository deptRepo;
	
	

	@Override
	public Student createUser(Student stud) {
		// TODO Auto-generated method stub
		return studentRepo.save(stud);
	}



	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return studentRepo.findAll();
	}



	@Override
	public Student getStudentById(int studId) {
		// TODO Auto-generated method stub
		Optional<Student> studentId = studentRepo.findById(studId);
		return studentId.get();
	}



	@Override
	public void deleteStudentById(int studId) {
		// TODO Auto-generated method stub
		 studentRepo.deleteById(studId);
	}


	
	@Override
	public Student updateStudentById(int studId, Student stud) {
	    Student oldStudent = studentRepo.findById(studId)
	            .orElseThrow(() -> new RuntimeException("Student with id: " + studId + " not found"));

	    // Update only if provided in request
	    if (stud.getStudentName() != null) {
	        oldStudent.setStudentName(stud.getStudentName());
	    }
	    if (stud.getStudentAge() != 0) { // assuming age can't be 0
	        oldStudent.setStudentAge(stud.getStudentAge());
	    }
	    if (stud.getDept() != null) {
	        oldStudent.setDept(stud.getDept());
	    }

	    return studentRepo.save(oldStudent);
	}
	
	

}
