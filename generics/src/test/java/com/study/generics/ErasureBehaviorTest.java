package com.study.generics;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertSame;

public class ErasureBehaviorTest {

    @Test
    public void listRuntimeClassIsSameRegardlessOfTypeArgument() {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        assertSame(strings.getClass(), integers.getClass());
    }
}
