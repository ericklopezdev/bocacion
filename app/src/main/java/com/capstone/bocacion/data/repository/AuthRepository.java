package com.capstone.bocacion.data.repository;

import com.capstone.bocacion.data.firebase.FirebaseAuthManager;
import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;

import java.util.HashMap;
import java.util.Map;

public class AuthRepository {

    private FirebaseAuthManager authManager;
    private FirestoreManager firestore;

    public AuthRepository() {
        authManager = new FirebaseAuthManager();
        firestore = new FirestoreManager();
    }

    public Task<AuthResult> register(String email, String password) {
        return authManager.register(email, password);
    }

    public Task<AuthResult> login(String email, String password) {
        return authManager.login(email, password);
    }

    public void logout() {
        authManager.logout();
    }

    public String getUid() {
        return authManager.getUid();
    }

    public Task<Void> saveUser(String userId, Map<String, Object> data) {
        return firestore.set(Constants.USERS, userId, data);
    }

    public Task<Void> sendVerification() {
        return authManager.sendEmailVerification();
    }

    public boolean isVerified() {
        return authManager.isEmailVerified();
    }

    public Task<Void> resetPassword(String email) {
        return authManager.sendPasswordReset(email);
    }
}