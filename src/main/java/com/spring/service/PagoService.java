package com.spring.service;

import java.util.List;
import com.spring.model.entidad.Pago;

public interface PagoService {

    List<Pago> listar();

    Pago buscar(int id);

    int guardar(Pago pago);

    int actualizar(Pago pago);

    int eliminar(int id);
    double totalVentas();
}