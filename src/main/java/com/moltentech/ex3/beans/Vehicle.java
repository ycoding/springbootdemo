package com.moltentech.ex3.beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class Vehicle implements InitializingBean, DisposableBean {
    @Override
    public void destroy() throws Exception {
        System.out.println(" Destroying Vehicle Bean");
    }

    private String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public Vehicle() {
        this.name = "Vehicle";
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void   sayHello(){
        System.out.println("printing Hello from component Vehicle bean");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.setName("Tesla");
    }
//    @PreDestroy
//    public void destroy(){
//        System.out.println("Destroying Vehicle bean");
//    }
//    @PostConstruct
//    public void initialize(){
//        this.setName("Audi");
//    }
}