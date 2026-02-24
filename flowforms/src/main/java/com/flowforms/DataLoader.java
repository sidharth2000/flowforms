package com.flowforms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.flowforms.model.ResponseType;
import com.flowforms.repository.ResponseTypeRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DataLoader {
	
	@Autowired
    ResponseTypeRepository responseTypeRepository;

    @PostConstruct
    @Transactional
    public void loadResponseTypes() {

        List<String> types = List.of(
                "TEXT",
                "LONG_TEXT",
                "SELECT",
                "MULTI_SELECT",
                "RATING",
                "NUMERIC_INTEGER",
                "NUMERIC_FLOAT",
                "STEPPER",
                "DATE"
        );

        
        for (String type : types) {
            if(responseTypeRepository.findByResponseType(type) == null) {  
            	ResponseType newType = new ResponseType();
            	newType.setResponseType(type);
            	responseTypeRepository.save(newType);
            }
        }      
    }
}