package dev.jawad.httpanalyzer.model;

public record AnalysisFinding(
        String type,    // "good", "warning", "bad"
        String title,
        String detail
) {}
