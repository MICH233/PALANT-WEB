package com.spring.service;

import com.spring.model.entidad.Administrador;

public interface AdministradorService {

    Administrador login(String usuario,String clave);

}