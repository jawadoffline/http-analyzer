package dev.jawad.httpanalyzer.controller;

import dev.jawad.httpanalyzer.service.HttpAnalyzerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AnalyzerController {

    private final HttpAnalyzerService analyzerService;

    public AnalyzerController(HttpAnalyzerService analyzerService) {
        this.analyzerService = analyzerService;
    }

    @GetMapping("/")
    public String home() {
        return "analyzer";
    }

    @PostMapping("/analyze")
    public String analyze(@RequestParam String url, Model model) {
        try {
            var result = analyzerService.analyze(url);
            model.addAttribute("result", result);
            return "fragments/analyzer-results";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "fragments/analyzer-error";
        } catch (Exception e) {
            model.addAttribute("error", "Could not reach the URL: " + e.getMessage());
            return "fragments/analyzer-error";
        }
    }
}
