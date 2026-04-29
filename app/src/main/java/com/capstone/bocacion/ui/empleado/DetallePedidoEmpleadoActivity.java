package com.capstone.bocacion.ui.empleado;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.PedidoRepository;

import java.util.HashMap;
import java.util.Map;

public class DetallePedidoEmpleadoActivity extends AppCompatActivity {

    private Button btnAceptar, btnRechazar, btnListo;
    private PedidoRepository repository;

    private String pedidoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_pedido_empleado);

        btnAceptar = findViewById(R.id.btnAceptar);
        btnRechazar = findViewById(R.id.btnRechazar);
        btnListo = findViewById(R.id.btnListo);

        repository = new PedidoRepository();

        pedidoId = getIntent().getStringExtra("pedidoId");

        btnAceptar.setOnClickListener(v -> actualizar("aceptado"));
        btnRechazar.setOnClickListener(v -> actualizar("rechazado"));
        btnListo.setOnClickListener(v -> actualizar("listo"));
    }

    private void actualizar(String estado) {

        Map<String, Object> data = new HashMap<>();
        data.put("estado", estado);

        repository.update(pedidoId, data)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
                    finish();
                });
    }
}