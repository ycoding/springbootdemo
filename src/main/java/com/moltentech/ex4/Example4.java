package com.moltentech.ex4;

import com.moltentech.ex4.beans.Car;
import com.moltentech.ex4.beans.Engine;
import com.moltentech.ex4.beans.Person;
import com.moltentech.ex4.beans.Vehicle;
import com.moltentech.ex4.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4 {
    static void main() {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var person = context.getBean(Person.class);
        var vehicle = context.getBean(Vehicle.class);
        System.out.println("Person name from Spring Context: " + person.getName());
        System.out.println("Vehicle name form Spring Context is "+vehicle.getName());
        System.out.println("Vehicle that person own is "+person.getVehicle());

        var car = context.getBean(Car.class);
        var engine = context.getBean(Engine.class);
        System.out.println("Car name from Spring Context: " + car.getName());
        System.out.println("Engine name form Spring Context is "+engine.getName());
        System.out.println("Engine that Car own is "+car.getEngine());

    }
}