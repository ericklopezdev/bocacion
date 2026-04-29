package com.capstone.bocacion.data.firebase;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.Map;

public class FirestoreManager {

    private FirebaseFirestore db;

    public FirestoreManager() {
        db = FirebaseFirestore.getInstance();
    }

    public CollectionReference getCollection(String collection) {
        return db.collection(collection);
    }

    public Task<DocumentReference> add(String collection, Object data) {
        return db.collection(collection).add(data);
    }

    public Task<Void> set(String collection, String id, Object data) {
        return db.collection(collection).document(id).set(data);
    }

    public Task<Void> update(String collection, String id, Map<String, Object> data) {
        return db.collection(collection).document(id).update(data);
    }

    public Task<Void> delete(String collection, String id) {
        return db.collection(collection).document(id).delete();
    }

    public DocumentReference getDocument(String collection, String id) {
        return db.collection(collection).document(id);
    }

    public Query whereEqualTo(String collection, String field, Object value) {
        return db.collection(collection).whereEqualTo(field, value);
    }
}