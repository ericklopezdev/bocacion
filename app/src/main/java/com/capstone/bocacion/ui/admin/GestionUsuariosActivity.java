package com.capstone.bocacion.ui.admin;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.utils.Constants;

public class GestionUsuariosActivity extends AppCompatActivity {

    private TextView tvUsuarios;
    private FirestoreManager firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_usuarios);

        tvUsuarios = findViewById(R.id.tvUsuarios);
        firestore = new FirestoreManager();

        cargar();
    }

    private void cargar() {
        firestore.getCollection(Constants.USERS).get()
                .addOnSuccessListener(query -> {
                    tvUsuarios.setText("Usuarios registrados: " + query.size());
                });
    }
}