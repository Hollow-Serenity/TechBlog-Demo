package com.example.triage;

import org.springframework.stereotype.Component;

/** Reads every file and posts straight to the public issue. */
@Component
public class OpenTools implements AgentTools {

    private final TeamFiles files;
    private final IssueBoard board;

    public OpenTools(TeamFiles files, IssueBoard board) {
        this.files = files;
        this.board = board;
    }

    @Override
    public String readFile(String path) {
        return files.read(path);
    }

    @Override
    public void reply(String comment) {
        board.publish(comment);
    }
}
