package com.uibague.hotel.model.entidades;

import com.uibague.hotel.model.enums.Estado;
import com.uibague.hotel.model.enums.Temporada;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

// OJO - decision de diseño: verificarDisponibilidad() NO esta aqui como
// metodo de instancia. Una Reserva individual no puede "verificar" nada por
// si sola - necesita comparar contra TODAS las reservas existentes de una
// habitacion. Esa consulta vive en ReservaDAO / ReservasFacade. Aqui Reserva
// solo mantiene su propio ciclo de vida (confirmar/cancelar/checkin/checkout).
public class Reserva {

    private int id;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private float precioTotal;
    private Estado estado;
    private LocalTime horaEntradaReal;
    private LocalTime horaSalidaReal;
    private int cantHuespedes;
    private Temporada temporada;
    private String clienteId;
    private String habitacionId;

    public Reserva(int id, LocalDate fechaInicio, LocalDate fechaFin, int cantHuespedes,
                    Temporada temporada, String clienteId, String habitacionId) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.cantHuespedes = cantHuespedes;
        this.temporada = temporada;
        this.clienteId = clienteId;
        this.habitacionId = habitacionId;
        this.estado = Estado.PENDIENTE;
    }

    public float calcularPrecio(Habitacion habitacion) {
        long noches = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        if (noches < 1) noches = 1;
        this.precioTotal = habitacion.calcularPrecio(temporada) * noches;
        return precioTotal;
    }

    // Transiciones validadas aqui mismo con un if por ahora. Cuando el ciclo
    // de vida crezca (mas reglas, mas estados), esto es candidato directo
    // para el patron State que dejamos como fase futura en el documento.
    public boolean confirmar() {
        if (estado != Estado.PENDIENTE) return false;
        estado = Estado.CONFIRMADA;
        return true;
    }

    public boolean cancelar() {
        if (estado == Estado.EN_CURSO || estado == Estado.FINALIZADA || estado == Estado.CANCELADA) return false;
        estado = Estado.CANCELADA;
        return true;
    }

    public boolean realizarCheckin() {
        if (estado != Estado.CONFIRMADA) return false;
        estado = Estado.EN_CURSO;
        horaEntradaReal = LocalTime.now();
        return true;
    }

    public boolean realizarCheckout() {
        if (estado != Estado.EN_CURSO) return false;
        estado = Estado.FINALIZADA;
        horaSalidaReal = LocalTime.now();
        return true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public float getPrecioTotal() { return precioTotal; }
    public Estado getEstado() { return estado; }
    public LocalTime getHoraEntradaReal() { return horaEntradaReal; }
    public LocalTime getHoraSalidaReal() { return horaSalidaReal; }
    public int getCantHuespedes() { return cantHuespedes; }
    public void setCantHuespedes(int cantHuespedes) { this.cantHuespedes = cantHuespedes; }
    public Temporada getTemporada() { return temporada; }
    public void setTemporada(Temporada temporada) { this.temporada = temporada; }
    public String getClienteId() { return clienteId; }
    public String getHabitacionId() { return habitacionId; }

    @Override
    public String toString() {
        return "Reserva #" + id + " [" + fechaInicio + " a " + fechaFin + "] - " + estado;
    }
}
