package com.study.generics.reflection;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/**
 * 知识点 9.4：Super Type Token 基类
 * 匿名子类保留 ParameterizedType 信息。
 */
public abstract class SuperTypeToken<T> {

    private final Type type;

    protected SuperTypeToken() {
        Type superClass = getClass().getGenericSuperclass();
        if (superClass instanceof ParameterizedType) {
            this.type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
        } else {
            throw new IllegalStateException("Missing type parameter.");
        }
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + type + "}";
    }
}
