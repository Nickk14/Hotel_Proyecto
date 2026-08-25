package com.uibague.hotel.model.dao;

import com.uibague.hotel.model.entidades.Usuario;
import java.util.List;

public interface UsuarioDAO {
    Usuario crear(Usuario usuario);
    Usuario buscarPorId(String id);
    List<Usuario> listarTodos();
    boolean actualizar(Usuario usuario);
    boolean eliminar(String id);
}
