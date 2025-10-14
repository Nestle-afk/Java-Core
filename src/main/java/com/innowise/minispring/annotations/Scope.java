package com.innowise.minispring.annotations;

import com.innowise.minispring.core.ScopeValues;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Scope {
    ScopeValues value();
}
