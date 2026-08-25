package com.uibague.hotel.model.facade;

import com.uibague.hotel.model.dao.HabitacionDAO;
import com.uibague.hotel.model.dao.ReservaDAO;
import com.uibague.hotel.model.dao.UsuarioDAO;
import com.uibague.hotel.model.entidades.Habitacion;
import com.uibague.hotel.model.entidades.Reserva;
import com.uibague.hotel.model.entidades.Usuario;

import java.time.LocalDate;
import java.util.List;

// Patron Facade: unico punto de entrada del Controller hacia el CRUD de las
// tres clases. El Controller NUNCA ve un DAO ni una linea de SQL - solo ve
// esta clase (idealmente por su interfaz IReservasFacade).
public class ReservasFacade implements IReservasFacade {

    private final UsuarioDAO usuarioDAO;
    private final ReservaDAO reservaDAO;
    private final HabitacionDAO habitacionDAO;

    public ReservasFacade(UsuarioDAO usuarioDAO, ReservaDAO reservaDAO, HabitacionDAO habitacionDAO) {
        this.usuarioDAO = usuarioDAO;
        this.reservaDAO = reservaDAO;
        this.habitacionDAO = habitacionDAO;
    }

    @Override
    public Usuario registrarUsuario(Usuario usuario) { return usuarioDAO.crear(usuario); }

    @Override
    public Usuario buscarUsuario(String id) { return usuarioDAO.buscarPorId(id); }

    @Override
    public List<Usuario> listarUsuarios() { return usuarioDAO.listarTodos(); }

    @Override
    public boolean actualizarUsuario(Usuario usuario) { return usuarioDAO.actualizar(usuario); }

    @Override
    public boolean eliminarUsuario(String id) { return usuarioDAO.eliminar(id); }

    @Override
    public Reserva registrarReserva(Reserva reserva, Habitacion habitacion) {
        if (!verificarDisponibilidad(reserva.getHabitacionId(), reserva.getFechaInicio(), reserva.getFechaFin())) {
            throw new IllegalStateException("La habitacion no esta disponible en esas fechas");
        }
        reserva.calcularPrecio(habitacion);
        return reservaDAO.crear(reserva);
    }

    @Override
    public Reserva buscarReserva(int id) { return reservaDAO.buscarPorId(id); }

    @Override
    public List<Reserva> listarReservas() { return reservaDAO.listarTodos(); }

    @Override
    public boolean actualizarReserva(Reserva reserva) { return reservaDAO.actualizar(reserva); }

    @Override
    public boolean eliminarReserva(int id) { return reservaDAO.eliminar(id); }

    @Override
    public boolean verificarDisponibilidad(String habitacionId, LocalDate fechaInicio, LocalDate fechaFin) {
        return reservaDAO.verificarDisponibilidad(habitacionId, fechaInicio, fechaFin);
    }

    @Override
    public Habitacion registrarHabitacion(Habitacion habitacion) { return habitacionDAO.crear(habitacion); }

    @Override
    public Habitacion buscarHabitacion(String id) { return habitacionDAO.buscarPorId(id); }

    @Override
    public List<Habitacion> listarHabitaciones() { return habitacionDAO.listarTodos(); }

    @Override
    public boolean actualizarHabitacion(Habitacion habitacion) { return habitacionDAO.actualizar(habitacion); }

    @Override
    public boolean eliminarHabitacion(String id) { return habitacionDAO.eliminar(id); }
}
