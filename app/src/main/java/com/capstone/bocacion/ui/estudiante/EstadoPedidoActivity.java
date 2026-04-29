package com.capstone.bocacion.ui.estudiante;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;

public class EstadoPedidoActivity extends AppCompatActivity {

    private TextView tvEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estado_pedido);

        tvEstado = findViewById(R.id.tvEstado);

        tvEstado.setText("Preparando...");
    }
}