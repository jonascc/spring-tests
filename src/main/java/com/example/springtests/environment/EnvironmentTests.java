package com.example.springtests.environment;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Slf4j
public class EnvironmentTests implements CommandLineRunner {

    private ApplicationContext appContext;

    private Environment env;

    private String strParam;

    private TutegoConfigurationProperties props;

    private TutegoConfigurationPropertiesRecord props2;

    private TutegoConfigurationNestedProperties props3;

    private Date4uProperties date4uProperties;

    public EnvironmentTests(ApplicationContext appContext, Environment env, @Value("str") String strParam, TutegoConfigurationProperties props,
                            TutegoConfigurationPropertiesRecord props2, TutegoConfigurationNestedProperties props3,
                            Date4uProperties date4uProperties) {
        this.appContext = appContext;
        this.env = env;
        this.strParam = strParam;
        this.props = props;
        this.props2 = props2;
        this.props3 = props3;
        this.date4uProperties = date4uProperties;
    }

    @Value("Jonas")
    private String nickname;

    @Value("${spring.application.name}")
    private String appName;

    private boolean isActive;

    private boolean isActive2;

    @Value("${test.value.not.found:this is a default value}")
    private String testValue;

    @Value("${nonExistingKey:1,2,3}")
    private int[] intArrayWithDefaults;

    @Value("${nonExistingKey:#{null}}")
    private String stringOrDefaultNull;

    @Value("${com.tut}")
    private long p;

    @Override
    public void run(String... args) throws Exception {
        log.info(env.getRequiredProperty("spring.application.name"));
        log.info(strParam);
        log.info(nickname);
        log.info(appName);
        log.info(String.valueOf(isActive));
        log.info(String.valueOf(isActive2));
        log.info(testValue);
        log.info(Arrays.toString(intArrayWithDefaults));
        log.info(stringOrDefaultNull);
        log.info("Homepage: {}", props.getHomepage());
        log.info(String.valueOf(props.getNumberOfSeminars()));
        log.info(props2.homepage());
        log.info(String.valueOf(props2.numberOfSeminars()));
        log.info("props3 homepage: {}", props3.getTutego().getHomepage());
        log.info(String.valueOf(date4uProperties.getFilesystem().getMinimumFreeDiskSpace()));

        System.out.println("Beans:");

        String[] beans = appContext.getBeanDefinitionNames();
        Arrays.sort(beans);
        for (String bean : beans) {
            System.out.println(bean);
        }
    }

    @Value("true")
    private void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    @Autowired
    private void setIsActive2(@Value("true") boolean isActive2) {
        this.isActive2 = isActive2;
    }

}
