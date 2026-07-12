package com.mvc.model;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class Student {
	
	private Integer studentId;
	private String name;
	private String Course;
	private Long MobileNo;

}
