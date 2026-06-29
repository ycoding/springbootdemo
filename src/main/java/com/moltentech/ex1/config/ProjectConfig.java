package com.moltentech.ex1.config;
import org.springframework.context.annotation.Bean;
import com.moltentech.ex1.beans.Vehicle;
import org.springframework.context.annotation.Configuration;

/*
Spring @Configuration is part of the spring core framework.
Spring Configuration annotation indicates that the class has @Bean definition
methods. So Spring container can process the class and generate Spring Beans
to be used in the application.
 */
@Configuration
public class ProjectConfig {
    /*
    @Bean annotation, which lets Spring know that it need to call this
    method when it initializes its context and adds the returned
    value to the context.
     */
    @Bean
    Vehicle vehicle1(){
        var veh = new Vehicle();
        veh.setName("Audi");
        return veh;
    }

    @Bean
    Vehicle vehicle2(){
        var veh = new Vehicle();
        veh.setName("Honda");
        return veh;
    }

    @Bean
    Vehicle vehicle3(){
        var veh = new Vehicle();
        veh.setName("Ferrari");
        return veh;
    }

}
