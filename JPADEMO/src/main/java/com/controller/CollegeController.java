package com.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.CollegeModel;
import com.service.CollegeService;

@RestController
public class CollegeController{

	@Autowired
	CollegeService service;
	
	@GetMapping("/student")
	public List<CollegeModel> getAll(){
		return service.getAllStu();
	}
	
	@PostMapping("/stu")
	public CollegeModel insert(@RequestBody CollegeModel model) {
		
		return service.insert(model);
	}
	
	@GetMapping("/get/{id}")
	public CollegeModel getByID(@PathVariable int id) {
		
		return service.getByID(id);
	}
	
	@PutMapping("/updt/{id}")
	public CollegeModel updtArea(@PathVariable int id,@RequestBody Map<String, String> payload) {
		return service.updateArea(id,payload.get("area"));
	}
	
}
