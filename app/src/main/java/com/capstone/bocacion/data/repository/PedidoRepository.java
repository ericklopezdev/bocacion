package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.Map;

public class PedidoRepository {

    private FirestoreManager firestore;

    public PedidoRepository() {
        firestore = new FirestoreManager();
    }

    public Task<Void> create(String id, Object pedido) {
        return firestore.set(Constants.PEDIDOS, id, pedido);
    }

    public Task<QuerySnapshot> getByUser(String userId) {
        return firestore.whereEqualTo(Constants.PEDIDOS, "userId", userId).get();
    }

    public Task<QuerySnapshot> getAll() {
        return firestore.getCollection(Constants.PEDIDOS).get();
    }

    public Task<Void> update(String id, Map<String, Object> data) {
        return firestore.update(Constants.PEDIDOS, id, data);
    }
}