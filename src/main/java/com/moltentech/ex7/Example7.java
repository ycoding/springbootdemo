package com.moltentech.ex7;

import com.moltentech.ex7.beans.MyService;
import com.moltentech.ex7.beans.UserSesion;
import com.moltentech.ex7.config.ProjectScopeConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example7 {
    static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectScopeConfig.class);
        var myService1= context.getBean(MyService.class);
        var myService2= context.getBean(MyService.class);
        System.out.println(myService1.hashCode());
        System.out.println(myService2.hashCode());

        var user1= context.getBean(UserSesion.class);
        var user2= context.getBean(UserSesion.class);
        System.out.println(user1.hashCode());
        System.out.println(user2.hashCode());
        System.out.println(user1.getSessionId());
        System.out.println(user2.getSessionId());
    }
}
