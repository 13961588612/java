package com.study.generics.pitfalls;

import java.io.*;

/**
 * 知识点 11.5：泛型与 Serializable — 序列化时类型信息丢失
 */
public class SerializableGenericDemo {

    public static void main(String[] args) throws Exception {
        DataHolder<String> original = new DataHolder<>("serializable");
        byte[] bytes = serialize(original);

        // 反序列化后类型信息依赖 stream 内容，非泛型参数
        Object restored = deserialize(bytes);
        System.out.println("restored class: " + restored.getClass().getName());
        System.out.println("value: " + ((DataHolder<?>) restored).getValue());
    }

    static class DataHolder<T> implements Serializable {
        private static final long serialVersionUID = 1L;
        private T value;

        DataHolder(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }
    }

    private static byte[] serialize(Serializable obj) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(obj);
        oos.close();
        return bos.toByteArray();
    }

    private static Object deserialize(byte[] bytes) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bytes));
        return ois.readObject();
    }
}
