package org.example;

import org.springframework.stereotype.Component;


public class Student {
    private int id;
    private String name;

    private Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
}
