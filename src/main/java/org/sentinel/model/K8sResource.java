package org.sentinel.model;

import java.util.Map;

public record K8sResource(String kind,String name, String namespace,
                          String source,Map<String,Object> doc) {
}
