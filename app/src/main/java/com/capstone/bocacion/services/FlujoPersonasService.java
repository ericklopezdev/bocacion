package com.capstone.bocacion.services;

import com.capstone.bocacion.data.firebase.RealtimeDatabaseManager;
import com.capstone.bocacion.utils.Constants;
import com.google.firebase.database.DatabaseReference;

import java.util.HashMap;
import java.util.Map;

public class FlujoPersonasService {

    private RealtimeDatabaseManager realtime;

    public FlujoPersonasService() {
        realtime = new RealtimeDatabaseManager();
    }

    public void actualizar(String hora, int personas, int usuariosApp) {

        String nivel;

        if (personas > 50) nivel = "alto";
        else if (personas > 20) nivel = "medio";
        else nivel = "bajo";

        Map<String, Object> data = new HashMap<>();
        data.put("hora", hora);
        data.put("nivel", nivel);
        data.put("cantidadPersonas", personas);
        data.put("usuariosApp", usuariosApp);

        DatabaseReference ref = realtime.getReference(Constants.FLUJO).child(hora);
        ref.setValue(data);
    }
}