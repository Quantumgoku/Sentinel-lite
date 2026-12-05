package org.sentinel.services;

import java.nio.file.Path;

public class Eval {

    private Path path;
    private String expectedResult;
    private Boolean llm;
    private String mockLLM;
    private Integer runs;

    public Eval(Path path, String expectedResult, Boolean llm, String mockLLM, Integer runs) {
        this.path = path;
        this.expectedResult = expectedResult;
        this.llm = llm;
        this.mockLLM = mockLLM;
        this.runs = runs;
    }
}
