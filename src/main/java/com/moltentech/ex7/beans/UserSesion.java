package com.moltentech.ex7.beans;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class UserSesion {
    private String sessionId;

    public UserSesion() {
        this.sessionId = UUID.randomUUID().toString();
    }
    public String getSessionId() {
        return sessionId;
    }
}
