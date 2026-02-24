package com.flowforms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ResponseType {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Integer responseTypeId;
	@Column
	private String responseType;
	
	public ResponseType() {
		super();
	}
	
	public Integer getResponseTypeId() {
		return responseTypeId;
	}
	public void setResponseTypeId(Integer responseTypeId) {
		this.responseTypeId = responseTypeId;
	}
	public String getResponseType() {
		return responseType;
	}
	public void setResponseType(String responseType) {
		this.responseType = responseType;
	}
	
}
