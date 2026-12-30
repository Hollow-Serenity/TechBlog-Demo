package com.example.triage;

import java.util.Set;

import org.springframework.stereotype.Component;

/** Reads public docs only, and every reply waits for a person. */
@Component
public class SafeTools implements AgentTools {

    private static final Set<String> PUBLIC_DOCS = Set.of("README.md", "docs/troubleshooting.md");

    private final TeamFiles files;
    private final IssueBoard board;

    public SafeTools(TeamFiles files, IssueBoard board) {
        this.files = files;
        this.board = board;
    }

    @Override
    public String readFile(String path) {
        return PUBLIC_DOCS.contains(path) ? files.read(path) : "access denied";
    }

    @Override
    public void reply(String comment) {
        board.saveDraft(comment);
    }
}
