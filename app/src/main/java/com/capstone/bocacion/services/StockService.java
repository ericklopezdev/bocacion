package com.capstone.bocacion.services;

import com.capstone.bocacion.utils.Constants;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Transaction;

public class StockService {

    private FirebaseFirestore db;

    public StockService() {
        db = FirebaseFirestore.getInstance();
    }

    public void reducirStock(String productoId, int cantidad, OnStockResult callback) {

        db.runTransaction((Transaction.Function<Void>) transaction -> {

            var docRef = db.collection(Constants.PRODUCTOS).document(productoId);
            var snapshot = transaction.get(docRef);

            Long stockActual = snapshot.getLong("stock");

            if (stockActual == null || stockActual < cantidad) {
                try {
                    throw new Exception("Sin stock");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            transaction.update(docRef, "stock", stockActual - cantidad);

            return null;

        }).addOnSuccessListener(aVoid -> {
            callback.onSuccess();
        }).addOnFailureListener(e -> {
            callback.onFailure(e.getMessage());
        });
    }

    public interface OnStockResult {
        void onSuccess();
        void onFailure(String error);
    }
}