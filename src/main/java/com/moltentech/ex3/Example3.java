package com.moltentech.ex3;

import com.moltentech.ex3.beans.Vehicle;
import com.moltentech.ex3.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example3 {
    static void main() {
      var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var veh = context.getBean(Vehicle.class);
        System.out.println("Vehicle name form Spring Context is "+veh.getName());
        veh.sayHello();
        context.close();
    }
}