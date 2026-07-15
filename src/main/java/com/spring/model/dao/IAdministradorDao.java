package com.spring.model.dao;

import com.spring.model.entidad.Administrador;

public interface IAdministradorDao {

    Administrador login(String usuario, String clave);

}