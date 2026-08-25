package com.uibague.hotel.model.facade;

import com.uibague.hotel.model.entidades.Habitacion;
import com.uibague.hotel.model.entidades.Reserva;
import com.uibague.hotel.model.entidades.Usuario;

import java.time.LocalDate;
import java.util.List;

// Los Controllers dependen de ESTA interfaz, nunca de ReservasFacade
// directamente (Inversion de Dependencias). El dia que quieran una segunda
// implementacion (por ejemplo una que registre auditoria de cada operacion),
// la crean sin tocar ni un Controller.
public interface IReservasFacade {

    // --- Usuario ---
    Usuario registrarUsuario(Usuario usuario);
    Usuario buscarUsuario(String id);
    List<Usuario> listarUsuarios();
    boolean actualizarUsuario(Usuario usuario);
    boolean eliminarUsuario(String id);

    // --- Reserva ---
    Reserva registrarReserva(Reserva reserva, Habitacion habitacion);
    Reserva buscarReserva(int id);
    List<Reserva> listarReservas();
    boolean actualizarReserva(Reserva reserva);
    boolean eliminarReserva(int id);
    boolean verificarDisponibilidad(String habitacionId, LocalDate fechaInicio, LocalDate fechaFin);

    // --- Habitacion ---
    Habitacion registrarHabitacion(Habitacion habitacion);
    Habitacion buscarHabitacion(String id);
    List<Habitacion> listarHabitaciones();
    boolean actualizarHabitacion(Habitacion habitacion);
    boolean eliminarHabitacion(String id);
}
