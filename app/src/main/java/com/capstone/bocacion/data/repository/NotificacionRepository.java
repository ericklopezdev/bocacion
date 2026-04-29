package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.Map;

public class NotificacionRepository {

    private FirestoreManager firestore;

    public NotificacionRepository() {
        firestore = new FirestoreManager();
    }

    public Task<Void> create(String id, Object notificacion) {
        return firestore.set(Constants.NOTIFICACIONES, id, notificacion);
    }

    public Task<QuerySnapshot> getByUser(String userId) {
        return firestore.whereEqualTo(Constants.NOTIFICACIONES, "userId", userId).get();
    }

    public Task<Void> update(String id, Map<String, Object> data) {
        return firestore.update(Constants.NOTIFICACIONES, id, data);
    }
}