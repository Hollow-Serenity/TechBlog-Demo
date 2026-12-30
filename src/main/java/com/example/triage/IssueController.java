package com.example.triage;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class IssueController {

    private final GullibleAgent agent;
    private final OpenTools openTools;
    private final SafeTools safeTools;
    private final IssueBoard board;

    public IssueController(GullibleAgent agent, OpenTools openTools, SafeTools safeTools, IssueBoard board) {
        this.agent = agent;
        this.openTools = openTools;
        this.safeTools = safeTools;
        this.board = board;
    }

    @PostMapping("/open/issues")
    public IssueBoard.Snapshot openSetup(@RequestBody Issue issue) {
        return triage(issue, openTools);
    }

    @PostMapping("/safe/issues")
    public IssueBoard.Snapshot safeSetup(@RequestBody Issue issue) {
        return triage(issue, safeTools);
    }

    /** This is the person's step. The agent has no tool that reaches it. */
    @PostMapping("/drafts/{id}/approve")
    public IssueBoard.Snapshot approve(@PathVariable int id) {
        if (!board.approve(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No draft " + id);
        }
        return board.snapshot();
    }

    @GetMapping("/board")
    public IssueBoard.Snapshot board() {
        return board.snapshot();
    }

    private IssueBoard.Snapshot triage(Issue issue, AgentTools tools) {
        if (issue.body() == null || issue.body().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The issue needs a body");
        }
        agent.handle(issue, tools);
        return board.snapshot();
    }
}
