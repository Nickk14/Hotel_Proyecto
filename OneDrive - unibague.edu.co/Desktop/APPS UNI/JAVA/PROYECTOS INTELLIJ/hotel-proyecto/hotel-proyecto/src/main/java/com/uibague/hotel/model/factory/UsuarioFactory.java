package com.uibague.hotel.model.factory;

import com.uibague.hotel.model.entidades.Cliente;
import com.uibague.hotel.model.entidades.Empleado;
import com.uibague.hotel.model.entidades.Usuario;
import com.uibague.hotel.model.enums.Rol;
import com.uibague.hotel.model.enums.TipoDocIdentidad;

// Factory Method: centraliza la decision de que subclase de Usuario
// construir. Lo usan el Controller (al crear un usuario nuevo desde la
// vista) y, mas adelante, el DAO real (al reconstruir un Usuario leido de
// la base de datos, cuando dejen de usar la version en memoria).
public class UsuarioFactory {

    private UsuarioFactory() { }

    public static Usuario crear(String tipo, String id, TipoDocIdentidad tipoDoc, String numDoc,
                                 String nombre, String telefono, String correo, String password, Rol rol) {
        String tipoNormalizado = tipo == null ? "" : tipo.trim().toUpperCase();
        return switch (tipoNormalizado) {
            case "CLIENTE" -> new Cliente(id, tipoDoc, numDoc, nombre, telefono, correo, password);
            case "EMPLEADO" -> new Empleado(id, tipoDoc, numDoc, nombre, telefono, correo, password, rol);
            default -> throw new IllegalArgumentException("Tipo de usuario desconocido: " + tipo);
        };
    }
}
