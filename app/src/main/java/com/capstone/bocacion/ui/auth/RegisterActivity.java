package com.capstone.bocacion.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.AuthRepository;
import com.capstone.bocacion.data.repository.UsuarioRepository;
import com.capstone.bocacion.utils.Constants;
import com.capstone.bocacion.utils.Validators;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNombres, etApellidos, etCorreo, etTelefono, etDni, etPassword, etConfirmPassword;
    private Button btnRegister;

    private AuthRepository authRepository;
    private UsuarioRepository usuarioRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNombres = findViewById(R.id.etNombres);
        etApellidos = findViewById(R.id.etApellidos);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etDni = findViewById(R.id.etDni);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);

        authRepository = new AuthRepository();
        usuarioRepository = new UsuarioRepository();

        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {

        String nombres = etNombres.getText().toString().trim();
        String apellidos = etApellidos.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String dni = etDni.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirm = etConfirmPassword.getText().toString().trim();

        if (!Validators.isNotEmpty(nombres) ||
                !Validators.isNotEmpty(apellidos) ||
                !Validators.isValidEmail(correo) ||
                !Validators.isValidPhone(telefono) ||
                !Validators.isValidDNI(dni) ||
                !Validators.isValidPassword(password) ||
                !Validators.passwordsMatch(password, confirm)) {

            Toast.makeText(this, "Datos inválidos", Toast.LENGTH_SHORT).show();
            return;
        }

        usuarioRepository.getByEmail(correo).addOnSuccessListener(q1 -> {
            if (!q1.isEmpty()) {
                Toast.makeText(this, "Correo ya registrado", Toast.LENGTH_SHORT).show();
                return;
            }

            usuarioRepository.getByDni(dni).addOnSuccessListener(q2 -> {
                if (!q2.isEmpty()) {
                    Toast.makeText(this, "DNI ya registrado", Toast.LENGTH_SHORT).show();
                    return;
                }

                usuarioRepository.getByTelefono(telefono).addOnSuccessListener(q3 -> {
                    if (!q3.isEmpty()) {
                        Toast.makeText(this, "Teléfono ya registrado", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    crearCuenta(nombres, apellidos, correo, telefono, dni, password);

                });
            });
        });
    }

    private void crearCuenta(String nombres, String apellidos, String correo, String telefono, String dni, String password) {

        authRepository.register(correo, password)
                .addOnSuccessListener(authResult -> {

                    String uid = authRepository.getUid();
                    String username = generarUsername(nombres, apellidos);

                    Map<String, Object> user = new HashMap<>();
                    user.put("id", uid);
                    user.put("nombres", nombres);
                    user.put("apellidos", apellidos);
                    user.put("correo", correo);
                    user.put("telefono", telefono);
                    user.put("dni", dni);
                    user.put("username", username);
                    user.put("rol", Constants.ROL_ESTUDIANTE);
                    user.put("activo", true);
                    user.put("fechaRegistro", new Date());

                    authRepository.saveUser(uid, user)
                            .addOnSuccessListener(aVoid -> {
                                authRepository.sendVerification();
                                Toast.makeText(this, "Registro exitoso", Toast.LENGTH_LONG).show();
                                finish();
                            });

                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private String generarUsername(String nombres, String apellidos) {
        String[] parts = nombres.split(" ");
        String first = parts[0];
        String second = parts.length > 1 ? parts[1].substring(0,1) : "";
        String last = apellidos.split(" ")[0];
        return first + "." + second + "." + last;
    }
}