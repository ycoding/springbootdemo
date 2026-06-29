package com.moltentech.ex5.beans;

import org.springframework.stereotype.Component;

@Component("cappuccino")
public class Cappuccino implements Coffee {
    @Override
    public String makeCoffe() {
        return "Cappuccino Coffee";
    }
}
