package com.study.generics.pitfalls;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 11.6：泛型与 copy — 类型安全的深拷贝 API
 */
public class GenericCopyDemo {

    public static void main(String[] args) {
        List<String> original = new ArrayList<>();
        original.add("a");
        original.add("b");

        List<String> shallow = CopyUtils.shallowCopy(original);
        shallow.add("c");

        System.out.println("original = " + original);
        System.out.println("shallow = " + shallow);
    }

    static final class CopyUtils {
        private CopyUtils() {
        }

        public static <T> List<T> shallowCopy(List<? extends T> source) {
            return new ArrayList<>(source);
        }

        public static <T> void copyInto(List<? extends T> src, List<? super T> dest) {
            dest.clear();
            for (T item : src) {
                dest.add(item);
            }
        }
    }
}
