package org.sentinel.services;

import org.sentinel.discovery.Compose;
import org.sentinel.model.Architecture;
import org.sentinel.model.ArchitectureBuilder;
import org.sentinel.model.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Scan {

    private Path path;
    private Boolean llm;
    private String mockLLM;
    private String outDirectory;
    private Boolean slack;
    private String failOn;

    public Scan(Path path, Boolean llm, String mockLLM, String outDirectory, Boolean slack, String failOn) {
        this.path = path;
        this.llm = llm;
        this.mockLLM = mockLLM;
        this.outDirectory = outDirectory;
        this.slack = slack;
        this.failOn = failOn;
    }

    static List<String> skipDirectories = new ArrayList<>(Arrays.asList("node_modules",".git","dist",
            "build","vendor",".env"));

    static Set<String> collectibleSuffix = Set.of(".yml",".json",".yaml");

    public Architecture discover(String root) throws IOException {
        ArchitectureBuilder builder = new ArchitectureBuilder(root);
        ArrayList<Path> documents = walk(Path.of(root));
        while(!documents.isEmpty()){
            Path file = documents.removeFirst();
            String fileContent = String.join("\n", Files.readAllLines(file));
            builder.addFile(file.toString());
            if(isComposedoc(fileContent)){
                List<Service> serviceList = new Compose(file).parseCompose(file);
                builder.addServices(serviceList);
            }
        }
        return builder.build();
    }

    public static void testWalk(Path path) throws IOException {
        try(Stream<Path> paths = Files.walk(Paths.get(path.toString()))) {
            ArrayList<Path> documents = paths.filter(Files::isRegularFile)
                    .filter(f->skipDirectories.stream().noneMatch(f.toString()::contains))
                    .filter(f->{
                        String fileName = f.getFileName().toString();
                        return collectibleSuffix.stream().anyMatch(fileName::endsWith);
                    })
                    .collect(Collectors.toCollection(ArrayList::new));
            documents.forEach(IO::println);
        }
    }

    private ArrayList<Path> walk(Path path) throws IOException {
        ArrayList<Path> out =  new ArrayList<>();
        try(Stream<Path> paths = Files.walk(Paths.get(path.toString()))) {
            out = paths.filter(Files::isRegularFile)
                    .filter(f->skipDirectories.stream().noneMatch(f.toString()::contains))
                    .filter(f->{
                        String fileName = f.getFileName().toString();
                        return collectibleSuffix.stream().anyMatch(fileName::endsWith);
                    })
                    .collect(Collectors.toCollection(ArrayList::new));
            };
        return out;
    }

    private Boolean isComposedoc(String body){
        return (body.contains("image") || body.contains("build"));
    }

}
