package com.capstone.bocacion.ui.empleado;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.PedidoRepository;
import com.capstone.bocacion.models.Pedido;
import com.capstone.bocacion.ui.components.PedidoAdapter;

import java.util.ArrayList;
import java.util.List;

public class PedidosPendientesActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private PedidoAdapter adapter;
    private List<Pedido> lista;

    private PedidoRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedidos_pendientes);

        recycler = findViewById(R.id.recyclerPedidos);

        lista = new ArrayList<>();
        adapter = new PedidoAdapter(lista);
        recycler.setAdapter(adapter);

        repository = new PedidoRepository();

        cargar();
    }

    private void cargar() {
        repository.getAll().addOnSuccessListener(query -> {
            lista.clear();

            for (var doc : query.getDocuments()) {
                Pedido p = doc.toObject(Pedido.class);
                if (p != null && p.getEstado().equals("pendiente")) {
                    lista.add(p);
                }
            }

            adapter.notifyDataSetChanged();
        });
    }
}