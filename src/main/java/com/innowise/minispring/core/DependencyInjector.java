package com.innowise.minispring.core;

import com.innowise.minispring.annotations.Autowired;
import com.innowise.minispring.context.MiniApplicationContext;

import java.lang.reflect.Field;

public class DependencyInjector {
    private final MiniApplicationContext context;

    public DependencyInjector(MiniApplicationContext context) {
        this.context = context;
    }

    public void injectDependencies(Object bean) {
        Class<?> clazz = bean.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Autowired.class)) {
                injectField(bean, field);
            }
        }
    }

    private void injectField(Object bean, Field field) {
        try {
            field.setAccessible(true);
            Object dependency = context.getBean(field.getType());
            field.set(bean, dependency);
        } catch (Exception e) {
            throw new RuntimeException("Failed to inject dependency into field: " + field.getName(), e);
        }
    }
}
