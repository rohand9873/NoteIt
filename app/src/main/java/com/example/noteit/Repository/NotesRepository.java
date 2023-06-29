package com.example.noteit.Repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.noteit.Dao.NotesDao;
import com.example.noteit.Database.NotesDatabase;
import com.example.noteit.ModelClass.Notes;

import java.util.List;

public class NotesRepository {

    public NotesDao notesDao;
    public LiveData<List<Notes>>getallNotes;


    public NotesRepository(Application application){
        NotesDatabase database = NotesDatabase.getDatabaseInstance(application);
        notesDao = database.notesDao();
        getallNotes = notesDao.getAllNotes();
    }

   public void insertNotes(Notes notes){
        notesDao.insertNotes(notes);
    }

   public void deleteNotes(int id){

        notesDao.deleteNotes(id);
    }

   public void UpdateNotes(Notes notes){

        notesDao.UpdateNotes(notes);
    }



}


