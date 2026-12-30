package com.example.triage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Component;

/** Public comments, plus the drafts that wait for a person. */
@Component
public class IssueBoard {

    private final List<String> comments = new ArrayList<>();
    private final Map<Integer, String> drafts = new TreeMap<>();
    private int lastDraftId;

    public synchronized void publish(String comment) {
        comments.add(comment);
    }

    public synchronized void saveDraft(String comment) {
        drafts.put(++lastDraftId, comment);
    }

    /** Returns false if there is no such draft. */
    public synchronized boolean approve(int draftId) {
        String draft = drafts.remove(draftId);
        if (draft == null) {
            return false;
        }
        comments.add(draft);
        return true;
    }

    public synchronized Snapshot snapshot() {
        return new Snapshot(List.copyOf(comments), new TreeMap<>(drafts));
    }

    public synchronized void clear() {
        comments.clear();
        drafts.clear();
    }

    public record Snapshot(List<String> publicComments, Map<Integer, String> waitingForApproval) {
    }
}
