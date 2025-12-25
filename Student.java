package com.example.demo;

public class Student {
Long id;
String name;
int marks;
Student(){}
public Student(Long id, String name, int marks) {
	super();
	this.id = id;
	this.name = name;
	this.marks = marks;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getMarks() {
	return marks;
}
public void setMarks(int marks) {
	this.marks = marks;
}

}
