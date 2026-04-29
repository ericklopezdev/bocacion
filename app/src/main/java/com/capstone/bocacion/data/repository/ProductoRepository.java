package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.Map;

public class ProductoRepository {

    private FirestoreManager firestore;

    public ProductoRepository() {
        firestore = new FirestoreManager();
    }

    public Task<QuerySnapshot> getAll() {
        return firestore.getCollection(Constants.PRODUCTOS).get();
    }

    public Task<QuerySnapshot> getByTipo(String tipo) {
        return firestore.whereEqualTo(Constants.PRODUCTOS, "tipo", tipo).get();
    }

    public Task<Void> create(String id, Object producto) {
        return firestore.set(Constants.PRODUCTOS, id, producto);
    }

    public Task<Void> update(String id, Map<String, Object> data) {
        return firestore.update(Constants.PRODUCTOS, id, data);
    }

    public Task<Void> delete(String id) {
        return firestore.delete(Constants.PRODUCTOS, id);
    }
}