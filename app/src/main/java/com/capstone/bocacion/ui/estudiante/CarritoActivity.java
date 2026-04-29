package com.capstone.bocacion.ui.estudiante;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.model.Carrito;
import com.capstone.bocacion.ui.components.CarritoAdapter;

import java.util.ArrayList;
import java.util.List;

public class CarritoActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private CarritoAdapter adapter;
    private List<Carrito> lista;

    private Button btnPagar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        recycler = findViewById(R.id.recyclerCarrito);
        btnPagar = findViewById(R.id.btnPagar);

        lista = new ArrayList<>();
        adapter = new CarritoAdapter(lista);
        recycler.setAdapter(adapter);

        btnPagar.setOnClickListener(v ->
                startActivity(new Intent(this, PagoActivity.class)));
    }
}