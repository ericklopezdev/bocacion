package com.capstone.bocacion.services;

import com.capstone.bocacion.utils.Constants;

public class PagoService {

    public boolean validarCodigo(String codigo) {
        return codigo != null && codigo.length() >= 4;
    }

    public String getNumeroYape() {
        return Constants.YAPE_NUMBER;
    }

    public boolean procesarPago(String codigo, double monto) {
        return validarCodigo(codigo);
    }
}