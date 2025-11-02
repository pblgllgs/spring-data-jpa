package com.pblgllgs.baseentity.enums;

import lombok.Getter;

@Getter
public enum Value {

    USER("user"),
    ADMIN("admin");

    private final String value;

    Value(String value) {
        this.value = value;
    }
}
