package com.uibague.hotel;

import com.uibague.hotel.controller.HabitacionController;
import com.uibague.hotel.controller.ReservaController;
import com.uibague.hotel.controller.UsuarioController;
import com.uibague.hotel.model.dao.HabitacionDAO;
import com.uibague.hotel.model.dao.HabitacionDAOMemoria;
import com.uibague.hotel.model.dao.ReservaDAO;
import com.uibague.hotel.model.dao.ReservaDAOMemoria;
import com.uibague.hotel.model.dao.UsuarioDAO;
import com.uibague.hotel.model.dao.UsuarioDAOMemoria;
import com.uibague.hotel.model.facade.IReservasFacade;
import com.uibague.hotel.model.facade.ReservasFacade;
import com.uibague.hotel.view.VentanaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // AQUI se decide la implementacion concreta de cada DAO. Cuando el
        // equipo tenga base de datos, se cambian estas 3 lineas por
        // UsuarioDAOJDBC(), ReservaDAOJDBC(), HabitacionDAOJDBC() - nada mas
        // en TODO el proyecto se toca (ni Facade, ni Controllers, ni Vistas).
        UsuarioDAO usuarioDAO = new UsuarioDAOMemoria();
        ReservaDAO reservaDAO = new ReservaDAOMemoria();
        HabitacionDAO habitacionDAO = new HabitacionDAOMemoria();

        IReservasFacade facade = new ReservasFacade(usuarioDAO, reservaDAO, habitacionDAO);

        UsuarioController usuarioController = new UsuarioController(facade);
        HabitacionController habitacionController = new HabitacionController(facade);
        ReservaController reservaController = new ReservaController(facade);

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(usuarioController, habitacionController, reservaController);
            ventana.setVisible(true);
        });
    }
}
