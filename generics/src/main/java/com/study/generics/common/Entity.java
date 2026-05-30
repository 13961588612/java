package com.study.generics.common;

import java.io.Serializable;

public abstract class Entity<ID extends Serializable> implements Serializable {

    private ID id;

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }
}
