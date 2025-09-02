package com.hexaware.SpringBootApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexaware.SpringBootApplication.entity.Department;
import com.hexaware.SpringBootApplication.repository.DepartmentRepository;

@Service
public class DepartmentServiceImplementation implements DepartmentService{
	
	private DepartmentRepository deptRepo;
	
	public DepartmentServiceImplementation(DepartmentRepository deptRepo) {
		super();
		this.deptRepo = deptRepo;
	}

	@Override
	public Department createUser(Department dept) {
		// TODO Auto-generated method stub
		return deptRepo.save(dept);
	}

	@Override
	public List<Department> getAllDepartments() {
		// TODO Auto-generated method stub
		return deptRepo.findAll();
	}

	@Override
	public Department getDepartmentById(int deptId) {
		// TODO Auto-generated method stub
		Optional<Department> department = deptRepo.findById(deptId);
        return department.get();
	}

	@Override
	public void deleteDepartmentById(int deptId) {
		// TODO Auto-generated method stub
		deptRepo.deleteById(deptId);
		
	}

	@Override
	public Department updateDepartmentById(int deptId, Department dept) {
		// TODO Auto-generated method stub
		Department oldDept = deptRepo.findById(deptId)
				.orElseThrow(() -> new RuntimeException("Department with id: " + deptId + " not found"));
				if (dept.getDeptName() != null) {
            oldDept.setDeptName(dept.getDeptName());
        }

        return deptRepo.save(oldDept);
    }
	}











	