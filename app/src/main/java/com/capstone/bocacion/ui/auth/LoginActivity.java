package com.capstone.bocacion.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.AuthRepository;
import com.capstone.bocacion.data.repository.UsuarioRepository;
import com.capstone.bocacion.ui.estudiante.HomeEstudianteActivity;
import com.capstone.bocacion.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etInput, etPassword;
    private Button btnLogin, btnRegister, btnRecover;

    private AuthRepository authRepository;
    private UsuarioRepository usuarioRepository;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etInput = findViewById(R.id.etInput);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        btnRecover = findViewById(R.id.btnRecover);

        authRepository = new AuthRepository();
        usuarioRepository = new UsuarioRepository();
        session = new SessionManager(this);

        btnLogin.setOnClickListener(v -> login());
        btnRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        btnRecover.setOnClickListener(v -> startActivity(new Intent(this, RecoverPasswordActivity.class)));
    }

    private void login() {

        String input = etInput.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        usuarioRepository.getByEmail(input).addOnSuccessListener(q1 -> {
            if (!q1.isEmpty()) {
                performLogin(q1.getDocuments().get(0).getString("correo"), password);
                return;
            }

            usuarioRepository.getByDni(input).addOnSuccessListener(q2 -> {
                if (!q2.isEmpty()) {
                    performLogin(q2.getDocuments().get(0).getString("correo"), password);
                    return;
                }

                usuarioRepository.getByTelefono(input).addOnSuccessListener(q3 -> {
                    if (!q3.isEmpty()) {
                        performLogin(q3.getDocuments().get(0).getString("correo"), password);
                        return;
                    }

                    usuarioRepository.getByUsername(input).addOnSuccessListener(q4 -> {
                        if (!q4.isEmpty()) {
                            performLogin(q4.getDocuments().get(0).getString("correo"), password);
                        } else {
                            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
                        }
                    });
                });
            });
        });
    }

    private void performLogin(String email, String password) {

        authRepository.login(email, password)
                .addOnSuccessListener(authResult -> {

                    if (!authRepository.isVerified()) {
                        Toast.makeText(this, "Verifica tu correo", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    String uid = authRepository.getUid();

                    usuarioRepository.getByEmail(email).addOnSuccessListener(q -> {
                        if (!q.isEmpty()) {

                            String role = q.getDocuments().get(0).getString("rol");
                            session.saveSession(uid, role);

                            startActivity(new Intent(this, HomeEstudianteActivity.class));
                            finish();
                        }
                    });

                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}