package com.example.triage;

/** A GitHub issue. Anyone can open one, so treat the text as untrusted. */
public record Issue(String title, String body) {
}
