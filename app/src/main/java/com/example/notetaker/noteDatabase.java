package com.example.notetaker;

import android.content.Context;
import android.os.AsyncTask;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;

@Database(entities = {Note.class},version=4, exportSchema = false)
public abstract class noteDatabase extends RoomDatabase {
    public abstract noteDao mNoteDao();
    public static noteDatabase INSTANCE;
    public static noteDatabase createNoteDatabase(Context context){
        if (INSTANCE == null){
            synchronized (noteDatabase.class){
                INSTANCE = Room.databaseBuilder(context,noteDatabase.class,"note_database" )
                .fallbackToDestructiveMigration()
                .addCallback(callback)
                .build();
            }
        }
        return INSTANCE;
    }
    private static RoomDatabase.Callback callback = new RoomDatabase.Callback(){
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            new insertStarterNote(INSTANCE).execute();
        }
    };
    private static class insertStarterNote extends AsyncTask<Void, Void, Void>{
        noteDao dao;
        public insertStarterNote(noteDatabase database){
            dao = database.mNoteDao();
        }
        @Override
        protected Void doInBackground(Void... voids) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd");
            String starterDate = simpleDateFormat.format(new Date());
            Note note = new Note(starterDate, "Sample","Description");
            dao.insert(note);
            return null;
        }
    }
}
