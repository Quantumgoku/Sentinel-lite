package org.sentinel.model;

enum origin{
    RULE,
    LLM
}

public record Finding(String ruleId,Severity severity,String target,
                      String file,String message, String evidence, String fix,
                      origin origin) {
}
