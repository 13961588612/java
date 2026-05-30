package com.study.generics.patterns;

/**
 * 知识点 10.3：自类型返回（Self Type）Builder 模式
 */
public class SelfTypeBuilderDemo {

    public static void main(String[] args) {
        Email email = Email.builder()
                .to("user@example.com")
                .subject("Hello")
                .body("Generics")
                .build();
        System.out.println(email);
    }

    static class Email {
        private String to;
        private String subject;
        private String body;

        static EmailBuilder builder() {
            return new EmailBuilder();
        }

        @Override
        public String toString() {
            return "Email{to='" + to + "', subject='" + subject + "', body='" + body + "'}";
        }
    }

    static class EmailBuilder extends AbstractBuilder<EmailBuilder> {
        private final Email email = new Email();

        EmailBuilder to(String to) {
            email.to = to;
            return self();
        }

        EmailBuilder subject(String subject) {
            email.subject = subject;
            return self();
        }

        EmailBuilder body(String body) {
            email.body = body;
            return self();
        }

        Email build() {
            return email;
        }
    }

    abstract static class AbstractBuilder<T extends AbstractBuilder<T>> {
        @SuppressWarnings("unchecked")
        protected T self() {
            return (T) this;
        }
    }
}
