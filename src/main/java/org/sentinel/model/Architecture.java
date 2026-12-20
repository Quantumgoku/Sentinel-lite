package org.sentinel.model;

import java.util.List;

public record Architecture(String root,List<String> files,List<Service> services,
                           List<Edge> edges,List<Topic> topics,List<Endpoint> endpoints,
                           List<K8sResource> k8sResources,String warning) {
    public Architecture(String root) {
        this(root, List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), "");
    }

    public Architecture{
        files = List.copyOf(files);
        services = List.copyOf(services);
        edges = List.copyOf(edges);
        topics = List.copyOf(topics);
        endpoints = List.copyOf(endpoints);
        k8sResources = List.copyOf(k8sResources);
    }
}
