package com.harish.todo.repository;

import com.harish.todo.db.DBConnector;
import com.harish.todo.models.Note;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
public class NotesRepository {

//    Read notes
    public List<Note> getAllNotes(){
        List<Note> notes = new ArrayList<>();
        try{
            Connection connection = DBConnector.connectDB();
            String sql = "SELECT * FROM notes";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String message = rs.getString("message");
                Note note = new Note();
                note.setId(id);
                note.setTitle(title);
                note.setMessage(message);
                notes.add(note);
            }
        } catch (SQLException e) {
            System.out.println("Error in fetching All Notes!"+ e.getMessage());
        }
        return notes;
    }

    //    Read note
    public Note getNote(int id){
        Note note = null;
        try{
            Connection connection = DBConnector.connectDB();
            String sql = "SELECT * FROM notes WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int nid = rs.getInt("id");
                String title = rs.getString("title");
                String message = rs.getString("message");
                note = new Note();
                note.setId(nid);
                note.setTitle(title);
                note.setMessage(message);
            }
        } catch (SQLException e) {
            System.out.println("Error in fetching All Notes!");
        }
        return note;
    }

//    Create Note
    public void addNote(String title,String message){
        try{
            Connection connection = DBConnector.connectDB();
            String sql = "INSERT INTO notes(title,message) VALUES (?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1,title);
            ps.setString(2,message);
            ps.executeUpdate();
        }catch (SQLException e) {
            System.out.println("Error in fetching All Notes!");
        }
    }

//    Update Note
    public void updateNote(int id,String title,String message){
        try{
            Connection connection = DBConnector.connectDB();
            String sql = "UPDATE notes SET title = ?,message = ? WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1,title);
            ps.setString(2,message);
            ps.setInt(3,id);
            ps.executeUpdate();
        }catch (SQLException e) {
            System.out.println("Error in fetching All Notes!");
        }
    }

//    Delete Note
    public void deleteNote(int id){
        try{
            Connection connection = DBConnector.connectDB();
            String sql = "DELETE FROM notes WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error in fetching All Notes!");
        }
    }
}
