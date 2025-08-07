package com.example.notetaker;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class NoteVM extends AndroidViewModel {
    private LiveData<List<Note>> noteList;
    private noteRepository repository;
    public NoteVM(@NonNull Application application){
        super(application);
        repository = new noteRepository(application);
        noteList = repository.getmList();
    }
    public void insertNoteVM(Note note){
        repository.insertNote(note);
    }
    public void deleteNoteVM(){repository.deleteAll();}
    public void updateNoteVM(Note note){repository.updateNote(note);}
    public void deleteOneNoteVM(Note note){repository.deleteNote(note);}

    public LiveData<List<Note>> getNoteList() {
        return noteList;
    }
}
