package com.capstone.bocacion.data.model;

public class Empleado extends Usuario {

    public Empleado() {}

    public Empleado(Usuario usuario) {
        super(
                usuario.getId(),
                usuario.getNombres(),
                usuario.getApellidos(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getDni(),
                usuario.getUsername(),
                "empleado",
                usuario.isActivo(),
                usuario.getFechaRegistro()
        );
    }
}