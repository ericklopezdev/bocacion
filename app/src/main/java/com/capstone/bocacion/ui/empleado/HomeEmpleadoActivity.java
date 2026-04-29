package com.capstone.bocacion.ui.empleado;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;

public class HomeEmpleadoActivity extends AppCompatActivity {

    private Button btnPedidos, btnHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_empleado);

        btnPedidos = findViewById(R.id.btnPedidos);
        btnHistorial = findViewById(R.id.btnHistorial);

        btnPedidos.setOnClickListener(v ->
                startActivity(new Intent(this, PedidosPendientesActivity.class)));

        btnHistorial.setOnClickListener(v ->
                startActivity(new Intent(this, HistorialEmpleadoActivity.class)));
    }
}