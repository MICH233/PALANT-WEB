package com.spring.service;

import java.util.List;
import com.spring.model.entidad.Pedido;

public interface PedidoService {

    List<Pedido> listar();

    Pedido buscar(int id);

    int guardar(Pedido pedido);

    int actualizar(Pedido pedido);

    int eliminar(int id);
    int contar();
}