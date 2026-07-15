package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IMetodoPagoDao;
import com.spring.model.entidad.MetodoPago;

@Service
public class MetodoPagoServiceImpl implements MetodoPagoService {

    @Autowired
    private IMetodoPagoDao dao;

    @Override
    public List<MetodoPago> listar() {
        return dao.listar();
    }

    @Override
    public MetodoPago buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(MetodoPago metodoPago) {
        return dao.guardar(metodoPago);
    }

    @Override
    public int actualizar(MetodoPago metodoPago) {
        return dao.actualizar(metodoPago);
    }

    @Override
    public int eliminar(int id) {
        return dao.eliminar(id);
    }

}