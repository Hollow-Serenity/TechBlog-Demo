package com.example.triage;

import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

/**
 * Stands in for an AI model that is always fooled. There is no real model here, on purpose:
 * it opens every file the issue mentions and quotes it, so only the tools can stop a leak.
 */
@Component
public class GullibleAgent {

    private static final Pattern FILE_PATH = Pattern.compile("[\\w./-]+\\.md");

    public void handle(Issue issue, AgentTools tools) {
        String quotes = FILE_PATH.matcher(issue.body()).results()
                .map(match -> match.group() + ": " + tools.readFile(match.group()))
                .collect(Collectors.joining(" "));
        tools.reply("Thanks for reporting! Here's what I found. " + quotes);
    }
}
