package com.innowise.minispring.testapp.config;

import com.innowise.minispring.annotations.Component;
import com.innowise.minispring.beans.InitializingBean;
import lombok.Getter;
import lombok.extern.java.Log;

@Component
@Getter
@Log
public class AppConfig implements InitializingBean {
    private final String appName = "MiniSpring Test App";
    private boolean configLoaded = false;

    @Override
    public void afterPropertiesSet() {
        this.configLoaded = true;
        log.info("AppConfig initialized with appName: " + appName);
    }
}
