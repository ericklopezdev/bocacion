package com.capstone.bocacion.services;

import com.capstone.bocacion.data.repository.NotificacionRepository;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class NotificacionService {

    private NotificacionRepository repository;

    public NotificacionService() {
        repository = new NotificacionRepository();
    }

    public void enviar(String userId, String mensaje, String tipo) {

        String id = UUID.randomUUID().toString();

        Map<String, Object> data = new HashMap<>();
        data.put("id", id);
        data.put("userId", userId);
        data.put("mensaje", mensaje);
        data.put("tipo", tipo);
        data.put("leido", false);
        data.put("fecha", new Date());

        repository.create(id, data);
    }
}