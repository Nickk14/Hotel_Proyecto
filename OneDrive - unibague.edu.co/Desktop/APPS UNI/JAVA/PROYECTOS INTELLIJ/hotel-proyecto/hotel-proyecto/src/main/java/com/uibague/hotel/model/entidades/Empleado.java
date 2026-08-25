package com.uibague.hotel.model.entidades;

import com.uibague.hotel.model.enums.Rol;
import com.uibague.hotel.model.enums.TipoDocIdentidad;

public class Empleado extends Usuario {

    private Rol rol;

    public Empleado(String id, TipoDocIdentidad tipoDocIdentidad, String numDocIdentidad,
                     String nombre, String telefono, String correo, String password, Rol rol) {
        super(id, tipoDocIdentidad, numDocIdentidad, nombre, telefono, correo, password);
        this.rol = rol;
    }

    // Un administrador tiene los permisos de cualquier rol; un asistente solo los suyos.
    public boolean gestionarPermisos(Rol rolRequerido) {
        return this.rol == Rol.ADMINISTRADOR || this.rol == rolRequerido;
    }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String getTipoUsuario() { return "EMPLEADO"; }
}
