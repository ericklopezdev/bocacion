package com.capstone.bocacion.ui.estudiante;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.ProductoRepository;
import com.capstone.bocacion.data.model.Producto;
import com.capstone.bocacion.ui.components.ProductoAdapter;

import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private ProductoAdapter adapter;
    private List<Producto> lista;

    private ProductoRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        recycler = findViewById(R.id.recyclerMenu);

        lista = new ArrayList<>();
        adapter = new ProductoAdapter(lista, producto -> {
            Intent i = new Intent(this, DetalleProductoActivity.class);
            i.putExtra("productoId", producto.getId());
            startActivity(i);
        });

        recycler.setAdapter(adapter);

        repository = new ProductoRepository();

        cargar();
    }

    private void cargar() {
        repository.getAll().addOnSuccessListener(query -> {
            lista.clear();
            for (var doc : query.getDocuments()) {
                Producto p = doc.toObject(Producto.class);
                if (p != null) lista.add(p);
            }
            adapter.notifyDataSetChanged();
        });
    }
}