package com.capstone.bocacion.ui.admin;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.data.repository.EstadisticasRepository;

public class ReportesActivity extends AppCompatActivity {

    private TextView tvReportes;
    private EstadisticasRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reportes);

        tvReportes = findViewById(R.id.tvReportes);
        repository = new EstadisticasRepository();

        cargar();
    }

    private void cargar() {
        repository.getHistorial().addOnSuccessListener(query -> {
            tvReportes.setText("Registros: " + query.size());
        });
    }
}