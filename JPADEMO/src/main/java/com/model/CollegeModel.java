package com.model;

import org.hibernate.annotations.DynamicUpdate;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity(name = "collegestudent")
@DynamicUpdate
public class CollegeModel {

	@Id
	private int id;
	private String name;
	private String area;
	private int age;
	private long phNo;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public long getPhNo() {
		return phNo;
	}
	public void setPhNo(long phNo) {
		this.phNo = phNo;
	}
	public CollegeModel(int id, String name, String area, int age, long phNo) {
		super();
		this.id = id;
		this.name = name;
		this.area = area;
		this.age = age;
		this.phNo = phNo;
	}
	public CollegeModel() {
		super();
	}
	
	
	
	
}
