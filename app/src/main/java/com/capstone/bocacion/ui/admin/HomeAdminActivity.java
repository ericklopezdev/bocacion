package com.capstone.bocacion.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;

public class HomeAdminActivity extends AppCompatActivity {

    private Button btnProductos, btnReportes, btnComparativas, btnUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_admin);

        btnProductos = findViewById(R.id.btnProductos);
        btnReportes = findViewById(R.id.btnReportes);
        btnComparativas = findViewById(R.id.btnComparativas);
        btnUsuarios = findViewById(R.id.btnUsuarios);

        btnProductos.setOnClickListener(v -> startActivity(new Intent(this, GestionProductosActivity.class)));
        btnReportes.setOnClickListener(v -> startActivity(new Intent(this, ReportesActivity.class)));
        btnComparativas.setOnClickListener(v -> startActivity(new Intent(this, ComparativasActivity.class)));
        btnUsuarios.setOnClickListener(v -> startActivity(new Intent(this, GestionUsuariosActivity.class)));
    }
}