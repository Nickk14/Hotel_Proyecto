package com.uibague.hotel.model.enums;

// En el diagrama, Habitacion.estado estaba tipeado como String. Lo convierto
// a enum por consistencia (Rol, Temporada y TipoHabitacion ya son enums en el
// mismo diagrama) y para evitar errores de texto libre ("Diponible", etc.).
public enum EstadoHabitacion {
    DISPONIBLE,
    OCUPADA,
    MANTENIMIENTO,
    LIMPIEZA
}
