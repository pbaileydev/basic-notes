package com.example.notetaker;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "note_table")
public class Note {
    @PrimaryKey(autoGenerate = true)
    private int keyId;
    @ColumnInfo(name = "day")
    private String day;
    @ColumnInfo(name = "text")
    private String text;
    @ColumnInfo(name = "description")
    private String description;
    public Note(String day, String text, String description){
        this.day = day;
        this.text = text;
        this.description = description;
    }

    public String getDay() {
        return day;
    }

    public String getText() {
        return text;
    }
    public void setDay(String day){
        this.day = day;
    }
    public void setText(String text){
        this.text = text;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setKeyId(int keyId) {
        this.keyId = keyId;
    }

    public int getKeyId() {
        return keyId;
    }
}
