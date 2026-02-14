package com.example.demo;

public class StudentDto {
 private int id;
 private String name;
 
 public StudentDto() {
	 
 }
 
public StudentDto(int id,String name) {
	 this.id = id;
	 this.name = name;
 }

public int getId() {
	return id;
}
 
public void setId(int Id) {
	this.id = id;
}

public String getName() {
	return name;
}
 
public void setName(int Name) {
	this.name = name;
}

}
