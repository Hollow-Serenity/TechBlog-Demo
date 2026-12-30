package com.example.triage;

/** Everything the agent can do. If it isn't here, the agent can't do it. */
public interface AgentTools {

    String readFile(String path);

    void reply(String comment);
}
