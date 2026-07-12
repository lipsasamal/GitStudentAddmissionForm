package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
 

import com.mvc.model.Student;

@Controller
public class StudentController {
	
	@GetMapping("/form")
	public String displayStudent( ){
		 
		return "form";
	}
	
	@PostMapping("/register")
	public String displayResult(@ModelAttribute Student student,Model model) {
		
		model.addAttribute("id",student.getStudentId());
		model.addAttribute("Name",student.getName());
		model.addAttribute("Course",student.getCourse());
		model.addAttribute("Phone",student.getMobileNo());
		
		return "Result";
	}

}
