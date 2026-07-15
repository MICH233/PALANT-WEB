package com.spring.model.dao;

import java.util.List;
import com.spring.model.entidad.Pedido;

public interface IPedidoDao {

    List<Pedido> listar();

    Pedido buscar(int id);

    int guardar(Pedido pedido);

    int actualizar(Pedido pedido);

    int eliminar(int id);

}