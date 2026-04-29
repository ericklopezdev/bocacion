package com.capstone.bocacion.data.model;

public class Estudiante extends Usuario {

    public Estudiante() {}

    public Estudiante(Usuario usuario) {
        super(
                usuario.getId(),
                usuario.getNombres(),
                usuario.getApellidos(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getDni(),
                usuario.getUsername(),
                "estudiante",
                usuario.isActivo(),
                usuario.getFechaRegistro()
        );
    }
}