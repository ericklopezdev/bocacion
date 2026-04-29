package com.capstone.bocacion.data.firebase;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class RealtimeDatabaseManager {

    private FirebaseDatabase database;

    public RealtimeDatabaseManager() {
        database = FirebaseDatabase.getInstance();
    }

    public DatabaseReference getReference(String path) {
        return database.getReference(path);
    }

    public DatabaseReference getChild(String path, String child) {
        return database.getReference(path).child(child);
    }
}