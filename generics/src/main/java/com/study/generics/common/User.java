package com.study.generics.common;

public class User extends Entity<Long> {

    private String name;

    public User() {
    }

    public User(Long id, String name) {
        setId(id);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{id=" + getId() + ", name='" + name + "'}";
    }
}
