package com.study.generics;

import com.study.generics.wildcards.PecsPrincipleDemo;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class PecsPrincipleTest {

    @Test
    public void copyFromIntegerToNumberList() {
        List<Integer> src = Arrays.asList(1, 2, 3);
        List<Number> dest = new ArrayList<>();
        PecsPrincipleDemo.copy(src, dest);
        assertEquals(3, dest.size());
        assertEquals(Integer.valueOf(1), dest.get(0));
    }

    @Test
    public void sumNumbers() {
        List<Number> numbers = new ArrayList<>(Arrays.asList(1, 2.5, 3L));
        assertEquals(6.5, PecsPrincipleDemo.sum(numbers), 0.001);
    }
}
