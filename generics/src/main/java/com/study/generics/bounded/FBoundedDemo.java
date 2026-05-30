package com.study.generics.bounded;

/**
 * 知识点 3.4：递归类型边界（F-Bounded）
 * Enum<E extends Enum<E>>、Builder 自类型返回
 */
public class FBoundedDemo {

    public static void main(String[] args) {
        Color red = Color.RED;
        System.out.println("enum: " + red.name());

        HttpClient client = new HttpClientBuilder()
                .timeout(5000)
                .retry(3)
                .build();
        System.out.println("client = " + client);
    }

    enum Color {
        RED, GREEN, BLUE
    }

    static class HttpClient {
        private int timeout;
        private int retry;

        static HttpClient buildFrom(Builder<?> builder) {
            HttpClient client = new HttpClient();
            client.timeout = builder.timeout;
            client.retry = builder.retry;
            return client;
        }

        @Override
        public String toString() {
            return "HttpClient{timeout=" + timeout + ", retry=" + retry + '}';
        }
    }

    static class HttpClientBuilder extends Builder<HttpClientBuilder> {
    }

    static class Builder<T extends Builder<T>> {
        protected int timeout = 3000;
        protected int retry = 0;

        @SuppressWarnings("unchecked")
        protected T self() {
            return (T) this;
        }

        T timeout(int timeout) {
            this.timeout = timeout;
            return self();
        }

        T retry(int retry) {
            this.retry = retry;
            return self();
        }

        HttpClient build() {
            return HttpClient.buildFrom(this);
        }
    }
}
