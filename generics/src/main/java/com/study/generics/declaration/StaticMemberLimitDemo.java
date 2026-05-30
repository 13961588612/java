package com.study.generics.declaration;

/**
 * 知识点 2.5：静态成员不能使用类的类型参数 T
 * 静态方法需声明自己的类型参数。
 */
public class StaticMemberLimitDemo {

    public static void main(String[] args) {
        // 静态方法使用独立类型参数
        String s = StaticMemberLimitDemo.<String>identity("static");
        System.out.println("identity: " + s);

        Holder<String> holder = new Holder<>("instance");
        System.out.println("instance method: " + holder.getValue());
    }

    static class Holder<T> {
        private T value;

        Holder(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }

        // 正确：静态方法声明自己的 <U>
        static <U> U identity(U value) {
            return value;
        }

        // 错误示例（注释掉）：
        // static T create(T value) { return value; }
        // static T staticField;
    }
}
