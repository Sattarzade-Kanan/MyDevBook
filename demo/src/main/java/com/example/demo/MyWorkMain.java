package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyWorkMain {

    @Value("${KenanBook.work}")
    private String work;

    @Value("${KenanBook.students}")
    private String students;

    @Value("${KenanBook.ball}")
    private Double ball;

    @Value("${KenanBook.teacher}")
    private String teacher;

    void showStudents(){
        System.out.println("Работа" + work);
        System.out.println("Студенты" + students);
        System.out.println("Баллы" + ball);
        System.out.println("Учитель" + teacher);


    }
}
