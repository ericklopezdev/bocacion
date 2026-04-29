package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;

public class CarritoRepository {

    private FirestoreManager firestore;

    public CarritoRepository() {
        firestore = new FirestoreManager();
    }

    public Task<Void> save(String userId, Object carrito) {
        return firestore.set(Constants.CARRITOS, userId, carrito);
    }

    public Task<Void> delete(String userId) {
        return firestore.delete(Constants.CARRITOS, userId);
    }
}