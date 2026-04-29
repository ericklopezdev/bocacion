package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.QuerySnapshot;

public class EstadisticasRepository {

    private FirestoreManager firestore;

    public EstadisticasRepository() {
        firestore = new FirestoreManager();
    }

    public Task<QuerySnapshot> getHistorial() {
        return firestore.getCollection(Constants.HISTORIAL).get();
    }
}