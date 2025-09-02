package com.hexaware.SpringBootApplication.entity;

import java.util.List;

import jakarta.persistence.CascadeType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.*;

@Entity
public class Department {
   
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int deptId;
	
	@Column(nullable = false)
	private String deptName;
	
	@OneToMany(mappedBy = "dept",cascade = CascadeType.ALL)
	private List<Student> stud;
	
	public Department() {
		super();
	}
	
	public Department(int deptId, String deptName) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
	}
	
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + "]";
	}
	
}
