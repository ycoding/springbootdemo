package com.moltentech.ex5.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("espresso")
//@Primary
public class Espresso implements Coffee {
    @Override
    public String makeCoffe() {
        return "Espresso Coffee";
    }
}
