package com.com.map.config;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseConfig {
    private static final String DB_URL = "https://alinamap-1ff5b-default-rtdb.asia-southeast1.firebasedatabase.app/";

    public static DatabaseReference getDatabaseReference(String path) {
        return FirebaseDatabase.getInstance(DB_URL).getReference(path);
    }
}