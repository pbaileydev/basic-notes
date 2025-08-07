package com.example.notetaker;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import java.util.List;

public class noteRepository {
    private noteDao mNoteDao;
    private LiveData<List<Note>> mList;

    public noteRepository(Application application) {
        mNoteDao = noteDatabase.createNoteDatabase(application).mNoteDao();
        mList = mNoteDao.getAll();
    }

    public LiveData<List<Note>> getmList() {
        return mList;
    }

    public void insertNote(Note note) {
        new insertAsyncTask(mNoteDao).execute(note);
    }

    public void deleteAll() {
        new deleteAsyncTask(mNoteDao).execute();
    }

    public void updateNote(Note note) {
        new updateAsyncTask(mNoteDao).execute(note);
    }

    public void deleteNote(Note note) {
        new deleteNoteAsyncTask(mNoteDao).execute(note);
    }

    static class insertAsyncTask extends AsyncTask<Note, Void, Void> {
        private noteDao insertDao;

        insertAsyncTask(noteDao dao) {
            insertDao = dao;
        }

        @Override
        protected Void doInBackground(Note... notes) {
            insertDao.insert(notes[0]);
            return null;
        }
    }

    static class deleteAsyncTask extends AsyncTask<Void, Void, Void> {
        private noteDao deleteDao;

        public deleteAsyncTask(noteDao dao) {
            deleteDao = dao;
        }

        @Override
        protected Void doInBackground(Void... voids) {
            deleteDao.deleteAll();
            return null;
        }
    }

    static class updateAsyncTask extends AsyncTask<Note, Void, Void> {
        private noteDao dao;

        public updateAsyncTask(noteDao pDao) {
            dao = pDao;
        }

        @Override
        protected Void doInBackground(Note... notes) {
            dao.update(notes[0]);
            return null;
        }
    }

    static class deleteNoteAsyncTask extends AsyncTask<Note, Void, Void> {
        private noteDao dao;

        public deleteNoteAsyncTask(noteDao pdao) {
            dao = pdao;
        }

        @Override
        protected Void doInBackground(Note... notes) {
            dao.delete(notes[0]);
            return null;
        }

    }
}

