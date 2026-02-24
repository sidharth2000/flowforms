package com.flowforms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class FormQuestions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer questionId;
	@Column
	private String questionNumber;
	@Column
	private String question;
	@OneToOne
	@JoinColumn(name="responseTypeId")
	private ResponseType responseType;
	@Column
	private Boolean isRequired;
	
	
	
	
}
