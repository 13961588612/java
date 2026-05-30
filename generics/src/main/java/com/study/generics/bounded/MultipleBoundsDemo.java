package com.study.generics.bounded;

import java.io.Serializable;

/**
 * 知识点 3.2：多重上界 T extends A & B & C
 * 类只能 extends 一个，接口可多个。
 */
public class MultipleBoundsDemo {

    public static void main(String[] args) {
        Processor<UserDto> processor = dto -> {
            dto.setProcessed(true);
            return dto.getName().toUpperCase();
        };

        UserDto dto = new UserDto("alice");
        String result = processor.process(dto);
        System.out.println("result = " + result + ", processed = " + dto.isProcessed());
    }

    interface Identifiable extends Serializable {
        Long getId();
    }

    interface Named {
        String getName();
    }

    static class UserDto implements Identifiable, Named {
        private Long id = 1L;
        private String name;
        private boolean processed;

        UserDto(String name) {
            this.name = name;
        }

        @Override
        public Long getId() {
            return id;
        }

        @Override
        public String getName() {
            return name;
        }

        boolean isProcessed() {
            return processed;
        }

        void setProcessed(boolean processed) {
            this.processed = processed;
        }
    }

    interface Processor<T extends Identifiable & Named> {
        String process(T input);
    }
}
