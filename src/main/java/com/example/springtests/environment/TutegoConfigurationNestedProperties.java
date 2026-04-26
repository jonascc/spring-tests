package com.example.springtests.environment;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("com")
public class TutegoConfigurationNestedProperties {

    private Tutego tutego;

    public Tutego getTutego() {
        return tutego;
    }

    public void setTutego(Tutego tutego) {
        this.tutego = tutego;
    }
}
