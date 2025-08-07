package com.example.notetaker;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import static androidx.lifecycle.ViewModelProviders.*;
import static com.example.notetaker.NewNote.DELETE;
import static com.example.notetaker.NewNote.DESCRIBE;
import static com.example.notetaker.NewNote.KEY_ID_TAG;
import static com.example.notetaker.NewNote.NUM_TAG;
import static com.example.notetaker.NewNote.TITLE_TAG;
import static com.example.notetaker.Settings.BACKGROUND;
import static com.example.notetaker.Settings.CHOICE;
import static com.example.notetaker.Settings.LISTCOLOR;

public class MainActivity extends AppCompatActivity {
    private NoteVM noteVM;
    private List<Note> nList;
    private RecyclerView.LayoutManager manager;
    private static final int NOTE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences myPrefs = getSharedPreferences(Settings.PREFS, MODE_PRIVATE);
        setTheme(myPrefs.getInt(CHOICE,R.style.AppTheme));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RelativeLayout homeLayout = (RelativeLayout) findViewById(R.id.home_background);
        homeLayout.setBackgroundColor(getColor(myPrefs.getInt(BACKGROUND,R.color.Default)));
        int color = myPrefs.getInt(BACKGROUND, R.color.Default);
        int listcolor = myPrefs.getInt(LISTCOLOR, R.color.List_Default);
        final NoteAdapter adapter = new NoteAdapter(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setAdapter(adapter);
        recyclerView.setBackgroundColor(getColor(color));
        noteVM = of(this).get(NoteVM.class);
        noteVM.getNoteList().observe(this, new Observer<List<Note>>() {
            @Override
            public void onChanged(List<Note> notes) {
                adapter.setListNotes(notes);
                nList = notes;
            }
        });
        Intent home = getIntent();
        if (home != null) {
            Integer deleteId = home.getIntExtra(DELETE,-1);
            if(deleteId != null){
                String titlestuff = home.getStringExtra(TITLE_TAG);
                String describeWords = home.getStringExtra(DESCRIBE);
                String id = home.getStringExtra(NUM_TAG);
                Note deleteNote = new Note(id,titlestuff,describeWords);
                deleteNote.setKeyId(deleteId);
                noteVM.deleteOneNoteVM(deleteNote);
            }
            String titlestuff = home.getStringExtra(TITLE_TAG);
            String describeWords = home.getStringExtra(DESCRIBE);
            String id = home.getStringExtra(NUM_TAG);
            int primarykey = home.getIntExtra(KEY_ID_TAG, -1);
            Note note = new Note(id,titlestuff,describeWords);
            note.setKeyId(primarykey);
            noteVM.updateNoteVM(note);
        }
        FloatingActionButton fab = findViewById(R.id.floatingActionButton);
        fab.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NewNote.class);
                startActivityForResult(intent, NOTE_REQUEST);
            }
        });


    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (NOTE_REQUEST == requestCode && resultCode == RESULT_OK) {
            Note newNote = new Note(data.getStringExtra(NUM_TAG), data.getStringExtra(NewNote.TITLE_TAG),data.getStringExtra(NewNote.DESCRIBE));


            noteVM.insertNoteVM(newNote);
        } else {
            return;
        }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.settings_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId()){
            case R.id.themes:
                Intent settingsIntent = new Intent(MainActivity.this, Settings.class);
                startActivity(settingsIntent);
                return true;
            case R.id.clear:
                AlertDialog.Builder alert = new AlertDialog.Builder(MainActivity.this);
                alert.setTitle("Clear");
                alert.setMessage("Would you like to delete all notes?");
                alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        noteVM.deleteNoteVM();
                    }
                });
                alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        return;
                    }
                });
                alert.create().show();
                return true;
            default:
                return true;
        }
    }
}
