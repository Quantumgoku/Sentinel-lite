package org.sentinel.model;

public record Endpoint(String method,String path,boolean authenticated,String source,String operationId) {
}
