package com.moltentech.ex7.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan(basePackages = {"com.moltentech.ex7.beans"})
public class ProjectScopeConfig {
}
