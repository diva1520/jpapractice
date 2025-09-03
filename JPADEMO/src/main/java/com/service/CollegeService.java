package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.model.CollegeModel;
import com.repo.CollegeDAO;

@Service
public class CollegeService {
	
	@Autowired
	CollegeDAO dao;

	@Autowired
	CollegeModel model;
	
	public List<CollegeModel>  getAllStu() {
		
		return dao.findAll();
		
	}


	public CollegeModel insert(CollegeModel model) {
		return dao.save(model);
	}
	
	public CollegeModel getByID(int id){
		
		Optional<CollegeModel>  opt = dao.findById(id);
		
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
			
		}
	}


	public CollegeModel updateArea(int id, String area) {
		
		 CollegeModel existing = dao.findById(id)
			        .orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found"));

			    existing.setArea(area); 
			    return dao.save(existing);
	}
}
