package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.QuerySnapshot;

public class UsuarioRepository {

    private FirestoreManager firestore;

    public UsuarioRepository() {
        firestore = new FirestoreManager();
    }

    public Task<QuerySnapshot> getByEmail(String email) {
        return firestore.whereEqualTo(Constants.USERS, "correo", email).get();
    }

    public Task<QuerySnapshot> getByDni(String dni) {
        return firestore.whereEqualTo(Constants.USERS, "dni", dni).get();
    }

    public Task<QuerySnapshot> getByTelefono(String telefono) {
        return firestore.whereEqualTo(Constants.USERS, "telefono", telefono).get();
    }

    public Task<QuerySnapshot> getByUsername(String username) {
        return firestore.whereEqualTo(Constants.USERS, "username", username).get();
    }
}