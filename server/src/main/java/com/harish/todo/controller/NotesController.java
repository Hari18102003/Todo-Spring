package com.harish.todo.controller;

import com.harish.todo.models.Note;
import com.harish.todo.service.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class NotesController {

    @Autowired
    private NotesService service;

    @GetMapping("/read")
    public List<Note> getNotes(){
        return service.getNotes();
    }

    @GetMapping("/read/{id}")
    public Note getNote(@PathVariable int id){
        return service.getNote(id);
    }

    @PostMapping("/create")
    public void addNote(@RequestBody Note note){
        service.addNote(note.getTitle(), note.getMessage());
    }

    @PutMapping("/update/{id}")
    public void updateNote(@PathVariable int id,@RequestBody Note note){
        service.updateNote(id,note.getTitle(),note.getMessage());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteNote(@PathVariable int id){
        service.deleteNote(id);
    }

}
