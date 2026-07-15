package com.spring.model.dao;

import java.util.List;
import com.spring.model.entidad.Cliente;

public interface IClienteDao {

    List<Cliente> listar();

    Cliente buscar(int id);

    int guardar(Cliente cliente);

    int actualizar(Cliente cliente);

    int eliminar(int id);

}