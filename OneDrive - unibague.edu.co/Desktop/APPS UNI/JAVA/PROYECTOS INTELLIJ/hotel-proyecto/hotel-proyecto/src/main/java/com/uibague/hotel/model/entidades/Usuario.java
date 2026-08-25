package com.uibague.hotel.model.entidades;

import com.uibague.hotel.model.enums.TipoDocIdentidad;

// Abstracta: nunca se crea un Usuario "a secas", siempre Cliente o Empleado.
// OJO - decision de diseño respecto al diagrama original: el diagrama le
// ponia crearCuenta(), eliminarCuenta() y buscarUsuarios() a Usuario como
// metodos de instancia. Eso viola SRP (un objeto Usuario no deberia saber
// buscar en la coleccion de TODOS los usuarios, ni crearse/eliminarse a si
// mismo de una base de datos - eso es trabajo del DAO/Facade). Por eso esos
// tres metodos NO estan aqui: crear/buscar/eliminar viven en UsuarioDAO y en
// ReservasFacade. Usuario solo se queda con lo que realmente es su propio
// comportamiento: iniciar sesion y actualizar sus propios datos.
public abstract class Usuario {

    protected String id;
    protected TipoDocIdentidad tipoDocIdentidad;
    protected String numDocIdentidad;
    protected String nombre;
    protected String telefono;
    protected String correo;
    protected String password;

    protected Usuario(String id, TipoDocIdentidad tipoDocIdentidad, String numDocIdentidad,
                       String nombre, String telefono, String correo, String password) {
        this.id = id;
        this.tipoDocIdentidad = tipoDocIdentidad;
        this.numDocIdentidad = numDocIdentidad;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.password = password;
    }

    public boolean iniciarSesion(String passwordIngresada) {
        return this.password != null && this.password.equals(passwordIngresada);
    }

    public void actualizarDatos(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Usado por UsuarioFactory / la vista para mostrar y reconstruir el tipo correcto.
    public abstract String getTipoUsuario();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public TipoDocIdentidad getTipoDocIdentidad() { return tipoDocIdentidad; }
    public void setTipoDocIdentidad(TipoDocIdentidad tipoDocIdentidad) { this.tipoDocIdentidad = tipoDocIdentidad; }
    public String getNumDocIdentidad() { return numDocIdentidad; }
    public void setNumDocIdentidad(String numDocIdentidad) { this.numDocIdentidad = numDocIdentidad; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return nombre + " (" + tipoDocIdentidad + " " + numDocIdentidad + ")";
    }
}
