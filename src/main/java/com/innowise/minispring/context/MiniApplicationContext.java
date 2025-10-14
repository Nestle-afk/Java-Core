package com.innowise.minispring.context;

import com.innowise.minispring.core.*;
import com.innowise.minispring.beans.InitializingBean;
import com.innowise.minispring.exception.NoSuchBeanException;
import lombok.Getter;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MiniApplicationContext {
    private final String basePackage;

    @Getter
    private final Map<String, Object> singletonBeans = new ConcurrentHashMap<>();

    @Getter
    private final Map<String, BeanDefinition> beanDefinitions = new ConcurrentHashMap<>();

    private final BeanScanner beanScanner;
    private final DependencyInjector dependencyInjector;

    public MiniApplicationContext(String basePackage) {
        this.basePackage = basePackage;
        this.beanScanner = new BeanScanner();
        this.dependencyInjector = new DependencyInjector(this);
        initializeContext();
    }

    private void initializeContext() {
        createDefinitions();
        createSingletons();
        injectDependencies();
        initializeBeans();
    }

    private void createDefinitions() {
        beanDefinitions.clear();
        beanDefinitions.putAll(
                beanScanner.scan(basePackage)
                        .stream()
                        .collect(Collectors.toConcurrentMap(BeanDefinition::getBeanName, Function.identity()))
        );
    }

    private void createSingletons() {
        singletonBeans.clear();
        singletonBeans.putAll(
                beanDefinitions.values()
                        .stream()
                        .filter(definition -> ScopeValues.SINGLETON.equals(definition.getScope()))
                        .collect(Collectors.toMap(BeanDefinition::getBeanName, this::createBean))
        );
    }

    private void injectDependencies() {
        singletonBeans.values().forEach(dependencyInjector::injectDependencies);
    }

    private void initializeBeans() {
        singletonBeans.values().forEach(this::initializeBean);
    }

    private Object createBean(BeanDefinition definition) {
        try {
            return definition.getBeanClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create bean: " + definition.getBeanName(), e);
        }
    }

    private void initializeBean(Object bean) {
        if (bean instanceof InitializingBean) {
            ((InitializingBean) bean).afterPropertiesSet();
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T getBean(Class<T> requiredType) {
        for (Object bean : singletonBeans.values()) {
            if (requiredType.isInstance(bean)) {
                return (T) bean;
            }
        }

        for (BeanDefinition definition : beanDefinitions.values()) {
            if (requiredType.isAssignableFrom(definition.getBeanClass()) &&
                    ScopeValues.PROTOTYPE.equals(definition.getScope())) {
                Object bean = createBean(definition);
                dependencyInjector.injectDependencies(bean);
                initializeBean(bean);
                return (T) bean;
            }
        }

        throw new NoSuchBeanException("No bean found for type: " + requiredType.getName());
    }
}
