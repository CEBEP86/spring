package ru.org.samsonov.backend.dto;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum TestType {
    STABLE("STABLE", 0),
    SCALABILITY("SCALABILITY", 1);

    private String stringValue;
    private Integer priority;

    TestType(String s, Integer priority) {
        this.stringValue = s;
        this.priority = priority;
    }

    @JsonValue
    public String getStringValue() {
        return stringValue;
    }
}
