package com.spring.model.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Administrador;

@Repository
public class AdministradorDaoImpl implements IAdministradorDao{

    @Autowired
    private JdbcTemplate template;

    @Override
    public Administrador login(String usuario,String clave){

        String sql="CALL usp_login(?,?)";

        try {

            return template.queryForObject(sql,
                    BeanPropertyRowMapper.newInstance(Administrador.class),
                    usuario,
                    clave);

        }catch(Exception e){

            return null;

        }

    }

}