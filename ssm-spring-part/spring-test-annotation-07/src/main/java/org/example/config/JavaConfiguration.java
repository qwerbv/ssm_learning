package org.example.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySources;

@Configuration
@ComponentScan(basePackages = "org.example.components")
public class JavaConfiguration {
}
