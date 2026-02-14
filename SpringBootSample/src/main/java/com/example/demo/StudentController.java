package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class StudentController {
	
   @GetMapping("/student") 
   public String student() {
	   return "Student Controller working";
   }
   
   @GetMapping("/student/Details") 
   public String studentDetails() {
	   return "name:kiss mode:offline Sub:java";
   }

   @GetMapping("/studentList") 
   public List<String> getusers() {
	   return List.of("name:kiss mode:offline Sub:java");
   }

   
   }

