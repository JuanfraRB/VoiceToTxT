package com.example.voicetotext.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String content;
    public long timestamp;

    public Note(String content, long timestamp) {
        this.content = content;
        this.timestamp = timestamp;
    }
}
