package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;



public class StudentService implements BeanNameAware, InitializingBean, DisposableBean {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    public void customInit(){
        System.out.println("Custom init method");
    }

    @Override
    public void setBeanName(String name){
        System.out.println("Bean name: " + name);
    }

    @PostConstruct
    public void postConstruct(){
        System.out.println("@postConstruct");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("afterPropertiesSet");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("@preDestroy");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("destroy()");
    }
}
