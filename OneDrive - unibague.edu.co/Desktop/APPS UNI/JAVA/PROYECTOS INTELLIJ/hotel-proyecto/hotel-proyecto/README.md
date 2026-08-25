# Sistema de Gestión de Reservas de Hotel — Tutorial de implementación

Proyecto **compilado y probado** (28 archivos .java, 0 errores, 18 pruebas funcionales pasando). Interfaz Swing funcional con CRUD real para `Usuario`, `Reserva` y `Habitacion`, usando **Facade** + **Factory Method** dentro de **MVC**, con **SOLID** aplicado. Persistencia en memoria por ahora — la interfaz funciona sin necesidad de base de datos.

---

## 1. Cómo importarlo en IntelliJ

1. Descomprime el `.zip`.
2. IntelliJ → `File > Open` → selecciona la carpeta descomprimida (la que tiene `pom.xml`).
3. IntelliJ detecta el `pom.xml` solo y configura el proyecto como Maven — no hay que tocar nada más.
4. Click derecho sobre `Main.java` (paquete `com.uibague.hotel`) → `Run 'Main.main()'`.
5. Debería abrirse una ventana con 3 pestañas: Usuarios, Habitaciones, Reservas — cada una con su tabla y su formulario de CRUD ya funcionando.

---

## 2. Orden en que se construyó (y en el que deberían entenderlo/ampliarlo)

No es orden alfabético ni por carpeta — es el orden en que cada capa depende de la anterior:

1. **Enums** (`model/enums/`) — no dependen de nada, van primero.
2. **Entidades** (`model/entidades/`) — dependen solo de los enums.
3. **DAO** (`model/dao/`) — dependen de las entidades. Interfaz + implementación en memoria.
4. **Factory** (`model/factory/`) — depende de las entidades.
5. **Facade** (`model/facade/`) — depende de los DAO. Es el patrón central de esta fase.
6. **Controller** (`controller/`) — depende solo de la Facade (nunca de los DAO directamente).
7. **View** (`view/`) — depende solo de los Controller.
8. **Main.java** — el único lugar donde todo se conecta (aquí, y solo aquí, se decide qué implementación concreta de cada DAO se usa).

Si necesitan agregar una clase nueva más adelante (por ejemplo `Pago`), sigan el mismo orden: enum de estado → entidad → DAO → método en la Facade → método en un Controller → pantalla en la Vista.

---

## 3. Qué hace cada clase

### Enums (`model/enums/`)
`Rol`, `Temporada`, `TipoDocIdentidad`, `TipoHabitacion` — vienen directo del diagrama de Lucid.
`Estado` y `EstadoHabitacion` — **se añadieron** porque el diagrama los referenciaba (`Reserva.estado`, `Habitacion.estado`) pero no estaban definidos como tipo en ningún lado.

### Entidades (`model/entidades/`)
`Usuario` (abstracta), `Empleado`, `Cliente`, `Reserva`, `Habitacion`. Cada una solo contiene su propio comportamiento — nada de SQL, nada de búsquedas sobre "todos los usuarios" (eso quedó en el DAO/Facade, no en la entidad, por Responsabilidad Única).

### DAO (`model/dao/`)
Una interfaz + una implementación en memoria por clase con CRUD (`Usuario`, `Reserva`, `Habitacion`). `ReservaDAO` además valida disponibilidad cruzando fechas contra las reservas activas de una habitación.

### Factory (`model/factory/`)
`UsuarioFactory.crear(tipo, ...)` decide si construir un `Cliente` o un `Empleado`. Lo usa la Vista al dar de alta un usuario nuevo.

### Facade (`model/facade/`)
`IReservasFacade` + `ReservasFacade`. Único punto de entrada del Controller hacia el CRUD. Aquí vive la regla de negocio "no se puede reservar una habitación ya ocupada en esas fechas".

### Controller (`controller/`)
Capa delgada: solo traduce entre lo que pide la Vista y lo que expone la Facade. Cero lógica de negocio, cero SQL.

### View (`view/`)
Swing. `VentanaPrincipal` (ventana con pestañas) + `PanelUsuarios`, `PanelHabitaciones`, `PanelReservas` (cada uno: tabla + formulario + botones Crear/Actualizar/Eliminar).

---

## 4. Cómo se probó (no solo "compila", sino "funciona")

Antes de entregarlo se corrió una batería de 18 pruebas contra la lógica real (Factory creando el tipo correcto, login con password bien y mal, cálculo de precio por temporada, rechazo de una reserva con fechas cruzadas, las 4 transiciones de estado de `Reserva` con sus casos inválidos, y CRUD completo). Las 18 pasaron. Eso no reemplaza que ustedes prueben la interfaz a mano, pero da una base sólida de que la lógica de abajo está bien.

---

## 5. Cuándo pasen a base de datos real

Este es el punto donde se nota que valió la pena usar Facade + interfaces DAO: **solo se toca `Main.java`.**

```java
// Antes:
UsuarioDAO usuarioDAO = new UsuarioDAOMemoria();

// Después de escribir UsuarioDAOJDBC implements UsuarioDAO:
UsuarioDAO usuarioDAO = new UsuarioDAOJDBC(conexion);
```

Ni `ReservasFacade`, ni los `Controller`, ni ninguna `View` cambian una sola línea — porque todos dependen de la interfaz (`UsuarioDAO`), nunca de `UsuarioDAOMemoria` directamente. Esa es la Inversión de Dependencias funcionando en la práctica, no solo en la teoría.

---

## 6. Pendientes conocidos (a propósito, fuera de alcance de esta fase)

- `Administrador`/`Recepcionista` como subclases de `Empleado`.
- `Pago` + patrón Strategy (`IProcesadorPago`).
- Patrón State para `Reserva.estado` (por ahora las transiciones se validan con `if` dentro de `Reserva`, que alcanza para 5 estados — si crecen las reglas, ahí se justifica el patrón completo).
- Conexión real a base de datos (JDBC) reemplazando las clases `*Memoria`.
