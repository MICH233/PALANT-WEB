package com.spring.model.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.BoletaVenta;

@Repository
public class BoletaDaoImpl implements IBoletaDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public BoletaVenta buscarUltimaBoleta() {

        String sql = "CALL usp_buscar_ultima_boleta()";

        return template.queryForObject(
                sql,
                BeanPropertyRowMapper.newInstance(BoletaVenta.class));

    }

}