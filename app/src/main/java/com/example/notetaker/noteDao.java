package com.example.notetaker;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Ignore;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface noteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    public void insert(Note note);
    @Query("SELECT * From note_table ORDER BY day desc")
    public LiveData<List<Note>> getAll();
    @Query("DELETE From note_table")
    public void deleteAll();
    @Update
    public void update(Note note);
    @Delete
    public void delete(Note note);
}
