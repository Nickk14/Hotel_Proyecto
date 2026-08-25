package com.uibague.hotel.controller;

import com.uibague.hotel.model.entidades.Habitacion;
import com.uibague.hotel.model.entidades.Reserva;
import com.uibague.hotel.model.facade.IReservasFacade;

import java.time.LocalDate;
import java.util.List;

public class ReservaController {
    private final IReservasFacade facade;

    public ReservaController(IReservasFacade facade) {
        this.facade = facade;
    }

    public Reserva crear(Reserva reserva, Habitacion habitacion) { return facade.registrarReserva(reserva, habitacion); }
    public Reserva buscar(int id) { return facade.buscarReserva(id); }
    public List<Reserva> listar() { return facade.listarReservas(); }
    public boolean actualizar(Reserva reserva) { return facade.actualizarReserva(reserva); }
    public boolean eliminar(int id) { return facade.eliminarReserva(id); }
    public boolean verificarDisponibilidad(String habitacionId, LocalDate inicio, LocalDate fin) {
        return facade.verificarDisponibilidad(habitacionId, inicio, fin);
    }
}
