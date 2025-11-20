package com.ashokreddy.Student_Management_System;

import com.ashokreddy.Student_Management_System.entity.Student;
import com.ashokreddy.Student_Management_System.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}

    @Autowired
    private StudentRepository studentRepository;
    @Override
    public void run(String... args) throws Exception {

//        Student student1 = new Student("Kota","Ashok Reddy","ashokreddyC4@gmail.com");
//        studentRepository.save(student1);
//        Student student2=new Student("Dudekula","HajiVali","haji12@gmail.com");
//        studentRepository.save(student2);
//        Student student3=new Student("Ala","Manohar","manohar@gmail.com");
//        studentRepository.save(student3);
//        Student student4=new Student("Kondepalli","Venkatesh","venky@gmail.com");
//        studentRepository.save(student4);
//
    }


}
