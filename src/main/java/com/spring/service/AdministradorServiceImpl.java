package com.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IAdministradorDao;
import com.spring.model.entidad.Administrador;

@Service
public class AdministradorServiceImpl implements AdministradorService{

    @Autowired
    private IAdministradorDao dao;

    @Override
    public Administrador login(String usuario,String clave){

        return dao.login(usuario, clave);

    }

}