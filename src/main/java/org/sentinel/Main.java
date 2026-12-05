package org.sentinel;

import org.sentinel.runner.SentinelCommand;
import picocli.CommandLine;

public class Main {

    static void main(String... args) {
        CommandLine cmd = new CommandLine(new SentinelCommand());
        cmd.execute(args);
    }
}
