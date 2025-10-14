package com.innowise.minispring.core;

import com.innowise.minispring.annotations.*;
import com.innowise.minispring.context.BeanDefinition;

import java.io.File;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.*;

public class BeanScanner {

    public Set<BeanDefinition> scan(String basePackage) {
        Set<BeanDefinition> beanDefinitions = new HashSet<>();
        Set<Class<?>> classes = findClassesInPackage(basePackage);

        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(Component.class)) {
                BeanDefinition beanDefinition = createBeanDefinition(clazz);
                beanDefinitions.add(beanDefinition);
            }
        }

        return beanDefinitions;
    }

    private BeanDefinition createBeanDefinition(Class<?> clazz) {
        BeanDefinition beanDefinition = new BeanDefinition();
        beanDefinition.setBeanClass(clazz);

        Component component = clazz.getAnnotation(Component.class);
        String beanName = component.value().isEmpty() ?
                getDefaultBeanName(clazz) : component.value();
        beanDefinition.setBeanName(beanName);

        if (clazz.isAnnotationPresent(Scope.class)) {
            Scope scope = clazz.getAnnotation(Scope.class);
            beanDefinition.setScope(scope.value());
        }

        // Find @Autowired fields
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Autowired.class)) {
                beanDefinition.getAutowiredFields().add(field);
            }
        }

        return beanDefinition;
    }

    private String getDefaultBeanName(Class<?> clazz) {
        String className = clazz.getSimpleName();
        return Character.toLowerCase(className.charAt(0)) + className.substring(1);
    }

    private Set<Class<?>> findClassesInPackage(String packageName) {
        Set<Class<?>> classes = new HashSet<>();
        String path = packageName.replace('.', '/');

        try {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            Enumeration<URL> resources = classLoader.getResources(path);

            while (resources.hasMoreElements()) {
                URL resource = resources.nextElement();
                if (resource.getProtocol().equals("file")) {
                    File directory = new File(resource.getFile());
                    if (directory.exists()) {
                        findClassesInDirectory(packageName, directory, classes);
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to scan package: " + packageName, e);
        }

        return classes;
    }

    private void findClassesInDirectory(String packageName, File directory, Set<Class<?>> classes) {
        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                findClassesInDirectory(packageName + "." + file.getName(), file, classes);
            } else if (file.getName().endsWith(".class")) {
                String className = packageName + '.' +
                        file.getName().substring(0, file.getName().length() - 6);
                try {
                    Class<?> clazz = Class.forName(className);
                    classes.add(clazz);
                } catch (ClassNotFoundException e) {
                    // Skip if class cannot be loaded
                }
            }
        }
    }
}
