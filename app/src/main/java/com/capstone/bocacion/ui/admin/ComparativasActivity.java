package com.capstone.bocacion.ui.admin;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.EstadisticasRepository;

public class ComparativasActivity extends AppCompatActivity {

    private TextView tvComparativas;
    private EstadisticasRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparativas);

        tvComparativas = findViewById(R.id.tvComparativas);
        repository = new EstadisticasRepository();

        cargar();
    }

    private void cargar() {
        repository.getHistorial().addOnSuccessListener(query -> {
            tvComparativas.setText("Comparativa de días: " + query.size());
        });
    }
}