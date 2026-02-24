package com.flowforms.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Form {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer formId;
	@Column(nullable = false)
	private String formName;
	@ManyToOne
	@JoinColumn(name = "user_id")
	User author;
	@Column
	private FormType formType;
	@Column
	private FormStatus formStatus;
	@Column
	LocalDateTime createdAt;
	@Column
	LocalDateTime modifiedAt;
	
}
