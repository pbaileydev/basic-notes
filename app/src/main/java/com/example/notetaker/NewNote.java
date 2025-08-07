package com.example.notetaker;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProviders;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Date;

import static com.example.notetaker.NoteAdapter.EDIT_DAY;
import static com.example.notetaker.NoteAdapter.EDIT_KEY_INT;
import static com.example.notetaker.NoteAdapter.EDIT_TITLE;
import static com.example.notetaker.Settings.BACKGROUND;
import static com.example.notetaker.Settings.CHOICE;
import static com.example.notetaker.Settings.LISTCOLOR;
import static com.example.notetaker.Settings.PREFS;

public class NewNote extends AppCompatActivity {
    public static final String NUM_TAG = "IMPORTANCE VALUE";
    public static final String TITLE_TAG = "TITLE VALUE";
    public static final String KEY_ID_TAG = "KEY TAG";
    public static final String DESCRIBE ="DESCRIBE TAG";
    public static final String DELETE = "DELETE TAG";
    EditText editText;
    EditText descriptionEdit;
    SimpleDateFormat simpleDay = new SimpleDateFormat("MM/dd/yy");
    String date = simpleDay.format(new Date());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS,MODE_PRIVATE);
        setTheme(sharedPreferences.getInt(CHOICE,R.style.AppTheme));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_note);

        Intent x = getIntent();
        RelativeLayout layout = findViewById(R.id.newNote);
        layout.setBackgroundColor(getColor(sharedPreferences.getInt(BACKGROUND,R.color.Default)));
        TextInputLayout textInputLayout1 = (TextInputLayout) findViewById(R.id.edit_title_layout);
        textInputLayout1.setBackgroundColor(getColor(sharedPreferences.getInt(LISTCOLOR,R.color.List_Default)));
        editText = (EditText) findViewById(R.id.edit_title);
        RelativeLayout relativeLayout = findViewById(R.id.description_layout);
        relativeLayout.setBackgroundColor(getColor(sharedPreferences.getInt(LISTCOLOR,R.color.List_Default)));
        descriptionEdit = (EditText) findViewById(R.id.description_edit);
        ImageView enterButton = (ImageView) findViewById(R.id.submit_note);
        ImageView deleteButton = (ImageView) findViewById(R.id.delete_note);

        String y = x.getStringExtra(NoteAdapter.EDIT_TITLE);
        final String a = x.getStringExtra(NoteAdapter.EDIT_DAY);
        final String descript = x.getStringExtra(NoteAdapter.EDIT_DESCRIPTION);
        final int z = x.getIntExtra(NoteAdapter.EDIT_KEY_INT,-1);

        if(y==null) {
            deleteButton.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    AlertDialog.Builder alert = new AlertDialog.Builder(NewNote.this);
                    alert.setTitle("Clear");
                    alert.setMessage("Would you like to delete your text?");
                    alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            editText.setText("");
                            descriptionEdit.setText("");
                        }
                    });
                    alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            return;
                        }
                    });
                    alert.create().show();

                }
            });
            enterButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent noteIntent = new Intent();

                    String title = editText.getText().toString();
                    String words = descriptionEdit.getText().toString();

                    if (TextUtils.isEmpty(editText.getText()) || TextUtils.isEmpty(descriptionEdit.getText())) {
                        Toast.makeText(NewNote.this, "Please fill in both blanks", Toast.LENGTH_LONG).show();
                    } else {
                        noteIntent.putExtra(NUM_TAG, date);
                        noteIntent.putExtra(TITLE_TAG, title);
                        noteIntent.putExtra(DESCRIBE, words);
                        setResult(RESULT_OK, noteIntent);
                        finish();
                    }

                }
            });
        }
        else{
            final Note note = new Note(a,y,descript);
            note.setKeyId(z);
            editText.setText(y);
            descriptionEdit.setText(descript);

            deleteButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AlertDialog.Builder alert = new AlertDialog.Builder(NewNote.this);
                    alert.setTitle("Clear");
                    alert.setMessage("Would you like to delete your text?");
                    alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Intent noteIntent = new Intent(NewNote.this,MainActivity.class);
                            noteIntent.putExtra(DELETE,note.getKeyId());
                            noteIntent.putExtra(NUM_TAG, note.getDay());
                            noteIntent.putExtra(TITLE_TAG,note.getText());
                            noteIntent.putExtra(DESCRIBE,note.getDescription());
                            startActivity(noteIntent);
                        }
                    });
                    alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            return;
                        }
                    });
                    alert.create().show();

                }
            });
            enterButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String title = editText.getText().toString();
                    String words = descriptionEdit.getText().toString();
                    Intent noteIntent = new Intent(NewNote.this,MainActivity.class);
                    if (TextUtils.isEmpty(editText.getText())  || TextUtils.isEmpty(descriptionEdit.getText())){
                        setResult(RESULT_CANCELED,noteIntent);
                        startActivity(noteIntent);
                    }
                    else{
                        noteIntent.putExtra(KEY_ID_TAG,z);
                        noteIntent.putExtra(NUM_TAG, date);
                        noteIntent.putExtra(TITLE_TAG, title);
                        noteIntent.putExtra(DESCRIBE,words);
                        startActivity(noteIntent);
                    }
                    finish();
                }
            });
        }




    }


}
