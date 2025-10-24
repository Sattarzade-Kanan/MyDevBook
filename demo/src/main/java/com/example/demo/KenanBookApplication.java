package com.example.demo;

import com.example.demo.config.AppSptring;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.demo")
public class KenanBookApplication {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(AppSptring.class);
		MyWorkMain book  =context.getBean(MyWorkMain.class);
		book.showStudents();
	}

}
