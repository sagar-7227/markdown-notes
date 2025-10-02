package com.example.markdownnotes.controller;

import com.example.markdownnotes.model.Note;
import com.example.markdownnotes.service.GrammarService;
import com.example.markdownnotes.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;
    private final GrammarService grammarService;

    // ✅ Grammar Check Endpoint
    @PostMapping("/check-grammar")
    public ResponseEntity<Map<String, String>> checkGrammar(@RequestBody Map<String, String> body) throws IOException {
        String text = body.get("text");
        String report = grammarService.checkGrammar(text);
        return ResponseEntity.ok(Map.of("report", report));
    }

    // ✅ Save Note
    @PostMapping
    public ResponseEntity<Note> saveNote(@RequestBody Map<String, String> body) {
        String title = body.get("title");
        String markdownText = body.get("markdownText");
        Note note = noteService.saveNote(title, markdownText);
        return ResponseEntity.ok(note);
    }

    // ✅ List Notes
    @GetMapping
    public ResponseEntity<List<Note>> listNotes() {
        return ResponseEntity.ok(noteService.listNotes());
    }

    // ✅ Render HTML
    @GetMapping("/{id}/render")
    public ResponseEntity<Map<String, String>> renderNote(@PathVariable Long id) {
        Note note = noteService.getNoteById(id);
        return ResponseEntity.ok(Map.of(
                "title", note.getTitle(),
                "html", note.getHtmlText()
        ));
    }
}
