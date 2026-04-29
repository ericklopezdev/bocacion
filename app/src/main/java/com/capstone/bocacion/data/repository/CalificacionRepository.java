package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.QuerySnapshot;

public class CalificacionRepository {

    private FirestoreManager firestore;

    public CalificacionRepository() {
        firestore = new FirestoreManager();
    }

    public Task<Void> create(String id, Object calificacion) {
        return firestore.set(Constants.CALIFICACIONES, id, calificacion);
    }

    public Task<QuerySnapshot> getByProducto(String productoId) {
        return firestore.whereEqualTo(Constants.CALIFICACIONES, "productoId", productoId).get();
    }
}