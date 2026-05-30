package com.study.generics.inheritance;

import com.study.generics.common.Box;
import com.study.generics.common.NumberBox;

/**
 * 知识点 5.2：具体类型继承 class StringBox extends Box<String>
 */
public class FixedTypeParamDemo {

    public static void main(String[] args) {
        StringBox box = new StringBox("fixed");
        System.out.println("StringBox: " + box.getValue());

        NumberBox numberBox = new NumberBox(42);
        System.out.println("NumberBox doubleValue = " + numberBox.doubleValue());
    }

    static class StringBox extends Box<String> {
        StringBox(String value) {
            super(value);
        }

        String upperCase() {
            return getValue().toUpperCase();
        }
    }
}
