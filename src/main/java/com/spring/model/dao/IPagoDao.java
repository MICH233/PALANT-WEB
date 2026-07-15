package com.spring.model.dao;

import java.util.List;
import com.spring.model.entidad.Pago;

public interface IPagoDao {

    List<Pago> listar();

    Pago buscar(int id);

    int guardar(Pago pago);

    int actualizar(Pago pago);

    int eliminar(int id);

}