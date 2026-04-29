package com.capstone.bocacion;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.ui.admin.HomeAdminActivity;
import com.capstone.bocacion.ui.auth.LoginActivity;
import com.capstone.bocacion.ui.empleado.HomeEmpleadoActivity;
import com.capstone.bocacion.ui.estudiante.HomeEstudianteActivity;
import com.capstone.bocacion.utils.Constants;
import com.capstone.bocacion.utils.SessionManager;

public class MainActivity extends AppCompatActivity {

    private SessionManager session;
    private FirestoreManager firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        session = new SessionManager(this);
        firestore = new FirestoreManager();

        verificarSesion();
    }

    private void verificarSesion() {

        if (!session.isLogged()) {
            irLogin();
            return;
        }

        String userId = session.getUserId();

        if (userId == null) {
            irLogin();
            return;
        }

        firestore.getDocument(Constants.USERS, userId)
                .get()
                .addOnSuccessListener(doc -> {

                    if (!doc.exists()) {
                        irLogin();
                        return;
                    }

                    String rol = doc.getString("rol");

                    if (rol == null) {
                        irLogin();
                        return;
                    }

                    switch (rol) {
                        case Constants.ROL_ADMIN:
                            startActivity(new Intent(this, HomeAdminActivity.class));
                            break;

                        case Constants.ROL_EMPLEADO:
                            startActivity(new Intent(this, HomeEmpleadoActivity.class));
                            break;

                        default:
                            startActivity(new Intent(this, HomeEstudianteActivity.class));
                            break;
                    }

                    finish();
                })
                .addOnFailureListener(e -> irLogin());
    }

    private void irLogin() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}