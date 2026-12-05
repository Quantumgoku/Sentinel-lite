package org.sentinel.services;

import org.sentinel.model.Architecture;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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

    public static Architecture discover(String root){
        Architecture arch = new Architecture(root);
        return arch;
    }

    public static void testWalk(Path path) throws IOException {
        try(Stream<Path> paths = Files.walk(Paths.get(path.toString()))) {
            paths.filter(Files::isRegularFile).forEach(p -> {
                IO.println(p.toString());
            });
        }
    }

    private Path walk(Path path, Path out) throws IOException {
        try(Stream<Path> paths = Files.walk(Paths.get(path.toString()))) {
            paths.filter(Files::isRegularFile).forEach(p -> {
                IO.println(p.toString());
            });
        }
        return out;
    }
}
