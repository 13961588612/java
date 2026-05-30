package com.study.generics;

import com.study.generics.reflection.TypeReference;
import org.junit.Test;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TypeTokenTest {

    @Test
    public void capturesListStringType() {
        Type type = new TypeReference<List<String>>() {}.getType();
        assertTrue(type instanceof ParameterizedType);
        ParameterizedType pt = (ParameterizedType) type;
        assertEquals(List.class, pt.getRawType());
        assertEquals(String.class, pt.getActualTypeArguments()[0]);
    }
}
