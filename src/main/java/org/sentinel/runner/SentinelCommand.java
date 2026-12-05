package org.sentinel.runner;

import org.sentinel.services.Eval;
import org.sentinel.services.Graph;
import org.sentinel.services.Scan;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.File;
import java.nio.file.Path;
import java.util.concurrent.Callable;

@Command(description = "sentinel-lite: discover a service architecture and review it for security risks",
        name = "sentinel",
        mixinStandardHelpOptions = true ,
        version = "sentinel 1.0.0",
        headerHeading = "Usage:%n%n",
        synopsisHeading = "",
        customSynopsis = {
                "sentinel scan  <repo> [--llm] [--mock-llm file] [--out dir] [--slack] [--fail-on severity]%n",
                "sentinel graph <repo>%n",
                "sentinel eval  <repo> [--expected file] [--llm] [--mock-llm file] [--runs n]"
        },
        descriptionHeading = "%nDescription:%n%n",
        parameterListHeading = "%nParameters:%n",
        optionListHeading = "%nOptions:%n")
public class SentinelCommand implements Callable<Void> {

    enum Commands{
        SCAN,
        GRAPH,
        EVAL
    }


    @Option(names = "--fail-on", description = "exit 1 if any finding is at or above this severity (for CLI)")
    private String failOn;

    @Option(names = {"-llm","--llm"}, description = "AI review pass")
    private Boolean llm = false;

    @Option(names = "--mock-llm", description = "use a canned LLM response instead of a real model")
    private String mockLlm;

    @Option(names = "--slack", description = "post a summary to SLACK_WEBHOOK_URL")
    private Boolean slack = false;

    @Option(names = {"-o","--out"}, description = "where to write architecture.json, findings.json, report.md (default: sentinel-out)")
    private String out = "sentinel-out";

    @Option(names = {"-e","--expected"}, description = "answer key for eval")
    private String expected;

    @Option(names = "--runs", description = "repeat the LLM pass n times; LLM output varies, so report the spread")
    private Integer run = 1;

    @Parameters(index = "0", description = "Command to Execute")
    private String command;

    @Parameters(index = "1",description = "Pointer to repo for scanning")
    private String repo;

    @Override
    public Void call() throws Exception {
        IO.println("Welcome to Sentinel Security Scanner");
        Path p = new File(repo).toPath();
        if(isLocalRepo(repo)){
            p = Path.of(repo).toAbsolutePath().normalize();
        }
        switch (command){
            case "scan":
//                new Scan(p,llm,mockLlm,out,slack,failOn);
                Scan.testWalk(p);
                break;
            case "graph":
                new Graph(p);
                break;
            case "eval":
                new Eval(p,expected,llm,mockLlm,run);
                break;
        }
        return null;
    }


    boolean isLocalRepo(String repo){
        if(!repo.contains("://") && !repo.contains("@")){
            return true;
        }
        return false;
    }
}
