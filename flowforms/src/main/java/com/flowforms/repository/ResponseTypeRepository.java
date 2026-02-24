package com.flowforms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flowforms.model.ResponseType;

@Repository
public interface ResponseTypeRepository extends JpaRepository<ResponseType,Integer> {

	Object findByResponseType(String type);
	
}
