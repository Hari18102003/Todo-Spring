package com.harish.todo.service;

import com.harish.todo.models.Note;
import com.harish.todo.repository.NotesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NotesService {

    @Autowired
    private NotesRepository repo;

    public List<Note> getNotes(){
        return repo.getAllNotes();
    }

    public Note getNote(int id){
        return repo.getNote(id);
    }

    public void addNote(String title,String message){
        repo.addNote(title,message);
    }

    public void updateNote(int id,String title,String message){
        repo.updateNote(id,title,message);
    }

    public void deleteNote(int id){
        repo.deleteNote(id);
    }

}
