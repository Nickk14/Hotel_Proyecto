package com.uibague.hotel.model.entidades;

import com.uibague.hotel.model.enums.TipoDocIdentidad;

public class Cliente extends Usuario {

    public Cliente(String id, TipoDocIdentidad tipoDocIdentidad, String numDocIdentidad,
                    String nombre, String telefono, String correo, String password) {
        super(id, tipoDocIdentidad, numDocIdentidad, nombre, telefono, correo, password);
    }

    @Override
    public String getTipoUsuario() { return "CLIENTE"; }
}
