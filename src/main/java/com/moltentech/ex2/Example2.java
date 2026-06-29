package com.moltentech.ex2;

import com.moltentech.ex2.beans.Vehicle;
import com.moltentech.ex2.config.AnotherProjectConfig;
import com.moltentech.ex2.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {
  static void main() {
    var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
    var veh = context.getBean("audiVehicle", Vehicle.class);
    System.out.println("Vehicle name form Spring Context is "+veh.getName());
    var vehicle = (Vehicle) context.getBean("myFavoriteVehicle");
    System.out.println("Vehicle name form Spring Context is "+vehicle.getName());
    var vhcle = context.getBean(Vehicle.class);
    System.out.println("Vehicle name form Spring Context is "+vhcle.getName());

    var helloWorld = context.getBean(String.class);
    System.out.println("String value form Spring Context is "+helloWorld);
  }
}