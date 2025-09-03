package com.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.CollegeModel;

@Repository
public interface CollegeDAO extends JpaRepository<CollegeModel, Integer>{

}
