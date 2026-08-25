package com.uibague.hotel.model.enums;

public enum TipoDocIdentidad {
    PA,   // Pasaporte
    CC,   // Cedula de ciudadania
    CE,   // Cedula de extranjeria
    PEP,  // Permiso especial de permanencia
    RC    // Registro civil
    // Nota: si el hotel puede alojar menores de 7 a 17 anios viajando con la
    // familia, falta TI (Tarjeta de Identidad) segun DANE. No la agrego aqui
    // para no salirme del diagrama que ya tienen acordado con la profesora;
    // es una linea para sumar cuando lo confirmen con el equipo.
}
