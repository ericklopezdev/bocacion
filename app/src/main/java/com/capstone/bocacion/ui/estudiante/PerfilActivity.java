package com.capstone.bocacion.ui.estudiante;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.firebase.FirebaseAuthManager;

public class PerfilActivity extends AppCompatActivity {

    private TextView tvUser;

    private FirebaseAuthManager auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        tvUser = findViewById(R.id.tvUser);
        auth = new FirebaseAuthManager();

        if (auth.getCurrentUser() != null) {
            tvUser.setText(auth.getCurrentUser().getEmail());
        }
    }
}