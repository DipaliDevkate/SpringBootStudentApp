package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    List<Student> students = new ArrayList<>(
        Arrays.asList(
            new Student(1L, "Meena", 89),
            new Student(2L, "Harish", 56),
            new Student(3L, "Kavita", 67)
        )
    );

    public List<Student> getAllStudents() {
        return students;
    }


	public Student getStudentById(Long id) {

		Student stud=students.stream()
				     .filter(s->s.getId()==id)
				     .findFirst()
				     .get();
		return stud;
	}



	public String addStudent(Student s) {
		// TODO Auto-generated method stub
		students.add(s);
		
		return "Inserted Successfully....";
	}


	public String updateStudent(Student s) {
for(Student stud:students) {
	if(s.getId()==stud.getId()) {
		stud.setName(s.getName());
		stud.setMarks(s.getMarks());
		return "Updated....";
	}
}
return "Not Found....";

	}


	public String deleteStudent(Long id) {
		// TODO Auto-generated method stub
		students.removeIf(s->s.getId()==id);
		return "Deleted......";
	}
    
}
