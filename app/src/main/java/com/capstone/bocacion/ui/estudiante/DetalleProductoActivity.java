package com.capstone.bocacion.ui.estudiante;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.firebase.FirestoreManager;
import com.capstone.bocacion.data.model.Producto;
import com.capstone.bocacion.utils.Constants;

public class DetalleProductoActivity extends AppCompatActivity {

    private TextView tvNombre, tvPrecio, tvDescripcion;
    private Button btnAgregar;

    private FirestoreManager firestore;
    private String productoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        tvNombre = findViewById(R.id.tvNombre);
        tvPrecio = findViewById(R.id.tvPrecio);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        btnAgregar = findViewById(R.id.btnAgregar);

        productoId = getIntent().getStringExtra("productoId");

        firestore = new FirestoreManager();

        cargar();

        btnAgregar.setOnClickListener(v ->
                Toast.makeText(this, "Agregado al carrito", Toast.LENGTH_SHORT).show());
    }

    private void cargar() {
        firestore.getDocument(Constants.PRODUCTOS, productoId)
                .get()
                .addOnSuccessListener(doc -> {
                    Producto p = doc.toObject(Producto.class);
                    if (p != null) {
                        tvNombre.setText(p.getNombre());
                        tvPrecio.setText("S/ " + p.getPrecio());
                        tvDescripcion.setText(p.getDescripcion());
                    }
                });
    }
}