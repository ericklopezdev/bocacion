package com.capstone.bocacion.ui.estudiante;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;

public class HomeEstudianteActivity extends AppCompatActivity {

    private Button btnMenu, btnCarrito, btnHistorial, btnPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_estudiante);

        btnMenu = findViewById(R.id.btnMenu);
        btnCarrito = findViewById(R.id.btnCarrito);
        btnHistorial = findViewById(R.id.btnHistorial);
        btnPerfil = findViewById(R.id.btnPerfil);

        btnMenu.setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));

        btnCarrito.setOnClickListener(v ->
                startActivity(new Intent(this, CarritoActivity.class)));

        btnHistorial.setOnClickListener(v ->
                startActivity(new Intent(this, HistorialActivity.class)));

        btnPerfil.setOnClickListener(v ->
                startActivity(new Intent(this, PerfilActivity.class)));
    }
}