package com.capstone.bocacion.ui.admin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.ProductoRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GestionProductosActivity extends AppCompatActivity {

    private EditText etNombre, etDescripcion, etPrecio, etStock, etTipo;
    private Button btnGuardar;

    private ProductoRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestion_productos);

        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        etPrecio = findViewById(R.id.etPrecio);
        etStock = findViewById(R.id.etStock);
        etTipo = findViewById(R.id.etTipo);
        btnGuardar = findViewById(R.id.btnGuardar);

        repository = new ProductoRepository();

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private void guardar() {

        String id = UUID.randomUUID().toString();

        Map<String, Object> data = new HashMap<>();
        data.put("id", id);
        data.put("nombre", etNombre.getText().toString());
        data.put("descripcion", etDescripcion.getText().toString());
        data.put("precio", Double.parseDouble(etPrecio.getText().toString()));
        data.put("stock", Integer.parseInt(etStock.getText().toString()));
        data.put("tipo", etTipo.getText().toString());
        data.put("activo", true);

        repository.create(id, data)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
                });
    }
}