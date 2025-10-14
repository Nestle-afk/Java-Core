package com.innowise.minispring.context;

import com.innowise.minispring.core.ScopeValues;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeanDefinition {
    private Class<?> beanClass;
    private String beanName;
    private ScopeValues scope = ScopeValues.SINGLETON;
    private List<Field> autowiredFields = new ArrayList<>();
}
