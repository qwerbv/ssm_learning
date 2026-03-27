package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Import(value = JavaConfigurationB.class)
@Configuration
public class JavaConfigurationA {
    public JavaConfigurationA() {
        System.out.println("JavaConfigurationA");
    }
}
