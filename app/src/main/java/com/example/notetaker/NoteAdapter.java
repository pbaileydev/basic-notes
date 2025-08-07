package com.example.notetaker;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Date;
import java.util.List;

import static com.example.notetaker.R.*;
import static com.example.notetaker.Settings.LISTCOLOR;
import static com.example.notetaker.Settings.PREFS;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {
    private Context mContext;
    private List<Note> listNotes;
    public static final String EDIT_TITLE = "NOTE_EDIT_TITLE";
    public static final String EDIT_KEY_INT = "NOTE_EDIT_KEY_INT";
    public static final String EDIT_DAY ="NOTE_EDIT_DAY";
    public static final String EDIT_DESCRIPTION ="NOTE_EDIT_DESCRIPTION";
    SharedPreferences sharedPreferences;
    public NoteAdapter(Context context){
        mContext = context;
        sharedPreferences = mContext.getSharedPreferences(PREFS,Context.MODE_PRIVATE);
    }

    public void setListNotes(List<Note> listNotes) {
        this.listNotes = listNotes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteAdapter.NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(mContext).inflate(layout.list_item,parent,false);
        v.setBackgroundColor(mContext.getColor(sharedPreferences.getInt(LISTCOLOR,color.List_Default)));
        NoteViewHolder hold = new NoteViewHolder(v);
        return hold;
    }

    @Override
    public void onBindViewHolder(@NonNull NoteAdapter.NoteViewHolder holder, int position) {
        if (listNotes == null) {
            holder.text1.setText("Empty");
            holder.text2.setText("Empty");
            holder.descriptionText.setText("Empty");
        } else {
            Note currentNote = listNotes.get(position);
            String myDay = currentNote.getDay();
            holder.text1.setText(myDay);
            holder.text2.setText(currentNote.getText());
            holder.descriptionText.setText(currentNote.getDescription());
        }
    }

    @Override
    public int getItemCount() {
        if (listNotes==null){
            return 0;
        }
        else {
            return listNotes.size();
        }
    }
    public class NoteViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
        TextView text1;
        TextView text2;
        TextView descriptionText;

        @Override
        public void onClick(View v) {
            int position = getLayoutPosition();
            Note item = listNotes.get(position);
            Intent editIntent = new Intent(mContext,NewNote.class);
            editIntent.putExtra(EDIT_TITLE,item.getText());
            editIntent.putExtra(EDIT_KEY_INT,item.getKeyId());
            editIntent.putExtra(EDIT_DAY,item.getDay());
            editIntent.putExtra(EDIT_DESCRIPTION,item.getDescription());
            mContext.startActivity(editIntent);

        }

        public NoteViewHolder(View v){
            super(v);
            text1 = (TextView) v.findViewById(id.text1);
            text2 = (TextView) v.findViewById(id.text2);
            descriptionText = (TextView) v.findViewById(id.description_item);
            v.setOnClickListener(this);
        }
    }
}
