package com.capstone.bocacion.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.AuthRepository;

public class RecoverPasswordActivity extends AppCompatActivity {

    private EditText etEmail;
    private Button btnRecover;
    private AuthRepository authRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recover_password);

        etEmail = findViewById(R.id.etEmail);
        btnRecover = findViewById(R.id.btnRecover);

        authRepository = new AuthRepository();

        btnRecover.setOnClickListener(v -> recover());
    }

    private void recover() {

        String email = etEmail.getText().toString().trim();

        authRepository.resetPassword(email)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Correo enviado", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}