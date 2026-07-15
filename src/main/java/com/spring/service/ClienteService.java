package com.spring.service;

import java.util.List;
import com.spring.model.entidad.Cliente;

public interface ClienteService {

    List<Cliente> listar();

    Cliente buscar(int id);

    int guardar(Cliente cliente);

    int actualizar(Cliente cliente);

    int eliminar(int id);
    int contar();
}