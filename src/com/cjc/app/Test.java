package com.cjc.app;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import com.cjc.model.Student;

public class Test {

	public static void main(String[] args) throws Exception {

		// Marshalling : Conversion of Java Object to XML Object

//		Student stu = new Student();
//
//		stu.setRollno(101);
//		stu.setName("John");
//		stu.setMarks(85.25f);
//
		
//		JAXBContext context = JAXBContext.newInstance(Student.class);
//
//		Marshaller marshaller = context.createMarshaller();
//
//		marshaller.marshal(stu, new File("student.xml"));
//
//		System.out.println("Java Object Converted To XML");

		
		//--------------------------------------------------------------------
		
		// Un-Marhsalling : Conversion of XML data into Java Object

		JAXBContext context = JAXBContext.newInstance(Student.class);

		Unmarshaller unmarshaller = context.createUnmarshaller();

		Student student = (Student) unmarshaller.unmarshal(new File("student.xml"));

		System.out.println("Student Rollno :" + student.getRollno());
		System.out.println("Student Name :" + student.getName());
		System.out.println("Student marks :" + student.getMarks());

	}

}
