package com.capstone.bocacion.ui.estudiante;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.capstone.bocacion.R;
import com.capstone.bocacion.services.PagoService;

public class PagoActivity extends AppCompatActivity {

    private EditText etCodigo;
    private Button btnPagar;

    private PagoService pagoService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago);

        etCodigo = findViewById(R.id.etCodigo);
        btnPagar = findViewById(R.id.btnConfirmar);

        pagoService = new PagoService();

        btnPagar.setOnClickListener(v -> pagar());
    }

    private void pagar() {

        String codigo = etCodigo.getText().toString();

        if (pagoService.procesarPago(codigo, 0)) {
            Toast.makeText(this, "Pago exitoso", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, EstadoPedidoActivity.class));
        } else {
            Toast.makeText(this, "Código inválido", Toast.LENGTH_SHORT).show();
        }
    }
}