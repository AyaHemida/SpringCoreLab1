package org.example;

public class DatabaseStudentRepository implements StudentRepository{
    @Override
    public void saveStudent() {
        System.out.println("Student Saved in database");
    }
}
