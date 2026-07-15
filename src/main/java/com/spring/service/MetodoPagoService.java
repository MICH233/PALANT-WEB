package com.spring.service;

import java.util.List;
import com.spring.model.entidad.MetodoPago;

public interface MetodoPagoService {

    List<MetodoPago> listar();

    MetodoPago buscar(int id);

    int guardar(MetodoPago metodoPago);

    int actualizar(MetodoPago metodoPago);

    int eliminar(int id);

}