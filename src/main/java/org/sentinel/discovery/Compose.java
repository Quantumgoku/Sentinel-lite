package org.sentinel.discovery;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.sentinel.model.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Compose {
    List<Service> services;
    Path file;

    public Compose(Path file) {
        this.file = file;
    }

    private ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

    public List<Service> parseCompose(Path file) throws IOException {
        List<Service> serviceList = new ArrayList<>();
        Service service = mapper.readValue(file.toFile(),Service.class);
        serviceList.add(service);
        return serviceList;
    }

}
