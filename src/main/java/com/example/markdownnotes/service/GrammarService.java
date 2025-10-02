package com.example.markdownnotes.service;

import org.languagetool.JLanguageTool;
import org.languagetool.language.BritishEnglish;
import org.languagetool.rules.RuleMatch;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class GrammarService {

    public String checkGrammar(String text) throws IOException {
        JLanguageTool langTool = new JLanguageTool(new BritishEnglish());
        List<RuleMatch> matches = langTool.check(text);

        StringBuilder sb = new StringBuilder();
        for (RuleMatch match : matches) {
            int start = match.getFromPos();
            int end = match.getToPos();
            String snippet = text.substring(
                    Math.max(0, start - 10),
                    Math.min(text.length(), end + 10)
            ).replaceAll("\\s+", " ");

            sb.append("Issue from char ")
                    .append(start)
                    .append(" to ")
                    .append(end)
                    .append(": ")
                    .append(match.getMessage())
                    .append("\nContext: ...")
                    .append(snippet)
                    .append("...\n")
                    .append("Suggestions: ")
                    .append(match.getSuggestedReplacements())
                    .append("\n\n");
        }

        return sb.isEmpty() ? "No grammar issues found!" : sb.toString();
    }
}
