package com.example.markdownnotes.repository;

import com.example.markdownnotes.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {}

