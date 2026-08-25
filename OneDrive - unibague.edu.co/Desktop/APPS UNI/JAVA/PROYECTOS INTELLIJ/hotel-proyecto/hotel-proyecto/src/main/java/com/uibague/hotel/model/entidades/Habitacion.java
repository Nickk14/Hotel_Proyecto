package com.uibague.hotel.model.entidades;

import com.uibague.hotel.model.enums.EstadoHabitacion;
import com.uibague.hotel.model.enums.Temporada;
import com.uibague.hotel.model.enums.TipoHabitacion;

public class Habitacion {

    private String habitacionId;
    private TipoHabitacion tipoHabitacion;
    private int piso;
    private float precioBase;
    private int capacidad;
    private EstadoHabitacion estado;

    public Habitacion(String habitacionId, TipoHabitacion tipoHabitacion, int piso,
                       float precioBase, int capacidad, EstadoHabitacion estado) {
        this.habitacionId = habitacionId;
        this.tipoHabitacion = tipoHabitacion;
        this.piso = piso;
        this.precioBase = precioBase;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    // Calculo parametrizado por tipo y temporada (en vez de una subclase por
    // tipo de habitacion - ver justificacion OCP en el documento de diseño).
    public float calcularPrecio(Temporada temporada) {
        float multiplicadorTipo = switch (tipoHabitacion) {
            case INDIVIDUAL -> 1.0f;
            case DOBLE, TWIN -> 1.4f;
            case TRIPLE -> 1.8f;
            case FAMILIAR -> 2.2f;
        };
        float multiplicadorTemporada = (temporada == Temporada.ALTA) ? 1.3f : 1.0f;
        return precioBase * multiplicadorTipo * multiplicadorTemporada;
    }

    public String getHabitacionId() { return habitacionId; }
    public void setHabitacionId(String habitacionId) { this.habitacionId = habitacionId; }
    public TipoHabitacion getTipoHabitacion() { return tipoHabitacion; }
    public void setTipoHabitacion(TipoHabitacion tipoHabitacion) { this.tipoHabitacion = tipoHabitacion; }
    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }
    public float getPrecioBase() { return precioBase; }
    public void setPrecioBase(float precioBase) { this.precioBase = precioBase; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public EstadoHabitacion getEstado() { return estado; }
    public void setEstado(EstadoHabitacion estado) { this.estado = estado; }

    @Override
    public String toString() {
        return habitacionId + " - " + tipoHabitacion + " (piso " + piso + ") - " + estado;
    }
}
