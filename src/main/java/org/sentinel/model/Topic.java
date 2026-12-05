package org.sentinel.model;

import java.util.List;

public record Topic(String name,List<String> producers,List<String> consumers) {
}
