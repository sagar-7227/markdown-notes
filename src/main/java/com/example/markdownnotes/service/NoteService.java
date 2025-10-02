package com.example.markdownnotes.service;

import com.example.markdownnotes.model.Note;
import com.example.markdownnotes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteRepository repository;

    private final Parser parser = Parser.builder().build();
    private final HtmlRenderer renderer = HtmlRenderer.builder().build();

    public Note saveNote(String title, String markdownText) {
        String html = renderMarkdown(markdownText);
        Note note = Note.builder()
                .title(title)
                .markdownText(markdownText)
                .htmlText(html)
                .build();
        return repository.save(note);
    }

    public List<Note> listNotes() {
        return repository.findAll();
    }

    public String renderMarkdown(String markdown) {
        return renderer.render(parser.parse(markdown));
    }

    public Note getNoteById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
    }
}
