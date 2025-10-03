package com.harish.todo.models;

import org.springframework.stereotype.Component;

@Component
public class Note {

    private int id;
    private String title;
    private String message;

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getMessage(){
        return this.message;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setMessage(String message){
        this.message = message;
    }

}
