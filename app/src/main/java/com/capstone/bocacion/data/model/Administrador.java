package com.capstone.bocacion.data.model;

public class Administrador extends Usuario {

    public Administrador() {}

    public Administrador(Usuario usuario) {
        super(
                usuario.getId(),
                usuario.getNombres(),
                usuario.getApellidos(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getDni(),
                usuario.getUsername(),
                "admin",
                usuario.isActivo(),
                usuario.getFechaRegistro()
        );
    }
}