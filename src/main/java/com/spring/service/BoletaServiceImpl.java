package com.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IBoletaDao;
import com.spring.model.entidad.BoletaVenta;

@Service
public class BoletaServiceImpl implements BoletaService {

    @Autowired
    private IBoletaDao dao;

    @Override
    public BoletaVenta buscarUltimaBoleta() {

        return dao.buscarUltimaBoleta();

    }

}