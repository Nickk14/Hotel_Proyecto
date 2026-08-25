package com.uibague.hotel.model.dao;

import com.uibague.hotel.model.entidades.Reserva;
import java.time.LocalDate;
import java.util.List;

public interface ReservaDAO {
    Reserva crear(Reserva reserva);
    Reserva buscarPorId(int id);
    List<Reserva> listarTodos();
    boolean actualizar(Reserva reserva);
    boolean eliminar(int id);

    // Cruza fechas contra las reservas activas (no CANCELADA) de la habitacion.
    boolean verificarDisponibilidad(String habitacionId, LocalDate fechaInicio, LocalDate fechaFin);
}
