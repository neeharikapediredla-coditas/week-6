package com.week_6_eval.week_6.config;
// in the question asked to demonstrate bean scope and java configuration
//this actually contains the custom configurations for beans like
// bean,scope,congiration annotation

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    // Singleton Bean (Default Scope)
    @Bean
    @Scope("singleton")
    public String singletonBean() {
        return "This is Singleton Bean";
    }

    // Prototype Bean
    @Bean
    @Scope("prototype")
    public String prototypeBean() {
        return "This is Prototype Bean";
    }

}