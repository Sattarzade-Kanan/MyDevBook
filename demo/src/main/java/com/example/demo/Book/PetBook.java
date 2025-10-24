package com.example.demo.Book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PetBook {
    private String title = "Здесь написанны все животные читайте !";
//    Value
    private Double price = 123.5;
    private int YearBook yearBook;
    private String aouther aouther ;
@Autowired
public BookPet(yearBook,aouther) {

}
    public void showBook(){
        System.out.println( "Описание"  + title);
        System.out.println( "Цена"  + price);
        System.out.println( "Сколько лет книги"  + YearBook);
        System.out.println( "Автор"  + aouther);

    }

}
