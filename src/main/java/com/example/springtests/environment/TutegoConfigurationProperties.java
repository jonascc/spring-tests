package com.example.springtests.environment;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("com.tutego")// setters are necessary for this to work
public class TutegoConfigurationProperties {

    private String homepage = "http://tutego.com";//default value; if the setter is called, the default value is overwritten

    public int getNumberOfSeminars() {
        return numberOfSeminars;
    }

    public void setNumberOfSeminars(int numberOfSeminars) {
        this.numberOfSeminars = numberOfSeminars;
    }

    private int numberOfSeminars;

    public String getHomepage() {
        return homepage;
    }

    public void setHomepage(String homepage) {
        this.homepage = homepage;
    }

}
