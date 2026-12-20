package org.sentinel.model;

import java.util.ArrayList;
import java.util.List;

public class ArchitectureBuilder {

    private final String root;

    private final List<String> files = new ArrayList<>();
    private final List<Service> services = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();
    private final List<Topic> topics = new ArrayList<>();
    private final List<Endpoint> endpoints = new ArrayList<>();
    private final List<K8sResource> k8sResources = new ArrayList<>();
    private String warning = "";

    public ArchitectureBuilder(String root) {
        this.root = root;
    }

    public void addFile(String file) {
        files.add(file);
    }

    public void addServices(List<Service> services) {
        this.services.addAll(services);
    }

    public void addEdges(List<Edge> edges) {
        this.edges.addAll(edges);
    }

    public void addTopics(List<Topic> topics) {
        this.topics.addAll(topics);
    }

    public void addEndpoints(List<Endpoint> endpoints) {
        this.endpoints.addAll(endpoints);
    }

    public void addK8sResources(List<K8sResource> resources) {
        this.k8sResources.addAll(resources);
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public Architecture build() {
        return new Architecture(
                root, files, services, edges,
                topics, endpoints, k8sResources, warning
        );
    }
}