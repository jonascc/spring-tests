package com.example.springtests.environment;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

//@Component isn't necessary here because we have @ConfigurationPropertiesScan in a configuration class (Application.java)
//the other alternative would be to have @EnableConfigurationProperties({TutegoConfigurationPropertiesRecord.class}) in the config class
@ConfigurationProperties(prefix = "com.tutego")// in a normal class the setter are going to be called; but in a record, the parameterized constructor is called directly
public record TutegoConfigurationPropertiesRecord(
        @DefaultValue("http://tutego.com") String homepage,
        int numberOfSeminars
) { }
