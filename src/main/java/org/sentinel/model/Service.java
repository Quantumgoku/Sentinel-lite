package org.sentinel.model;

import java.util.List;
import java.util.Map;

enum kind{
    COMPOSE,
    K8S
}

public record Service(String name,kind kind,String source,String namespace,String image,
                        String command,List<PortMapping> portMappings,List<Map.Entry<String,String>> env,
                      boolean privileged, boolean runAsNonRoot) {
}
