package com.innowise.minispring.testapp.repositories;

import com.innowise.minispring.annotations.*;
import com.innowise.minispring.beans.InitializingBean;
import com.innowise.minispring.core.ScopeValues;
import lombok.extern.java.Log;
import lombok.Getter;

@Component
@Scope(ScopeValues.PROTOTYPE)
@Log
public class UserRepository implements InitializingBean {

    @Getter
    private boolean initialized = false;

    private int instanceId = (int) (Math.random() * 1000);

    public String findUser() {
        return "John Doe from instance " + instanceId;
    }

    public int getInstanceId() {
        return instanceId;
    }

    @Override
    public void afterPropertiesSet() {
        this.initialized = true;
        log.info("UserRepository initialized with ID: " + instanceId);
    }
}
