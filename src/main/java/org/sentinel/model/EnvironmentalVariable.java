package org.sentinel.model;

public record EnvironmentalVariable(String name, String valueSource, boolean sensitive) {
}
