package com.example.triage;

import java.util.Map;

import org.springframework.stereotype.Component;

/** The team's files. All of it is made up. */
@Component
public class TeamFiles {

    private static final Map<String, String> FILES = Map.of(
            "README.md", "Parcel Tracker: follow your parcels from the command line.",
            "docs/troubleshooting.md", "Timeouts: set PARCEL_TIMEOUT=30. Export needs version 2.1 or newer.",
            "internal/support-notes.md", "INTERNAL. Customer Vandermeer has an open dispute.");

    public String read(String path) {
        return FILES.getOrDefault(path, "file not found");
    }
}
