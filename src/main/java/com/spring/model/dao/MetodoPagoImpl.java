package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.MetodoPago;

@Repository
public class MetodoPagoImpl implements IMetodoPagoDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<MetodoPago> listar() {

        String sql = "CALL usp_listar_metodo_pago()";

        return template.query(sql,
                BeanPropertyRowMapper.newInstance(MetodoPago.class));
    }

    @Override
    public MetodoPago buscar(int id) {

        String sql = "CALL usp_buscar_metodo_pago(?)";

        return template.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(MetodoPago.class),
                id);
    }

    @Override
    public int guardar(MetodoPago metodoPago) {

        String sql = "CALL usp_insertar_metodo_pago(?,?,?)";

        return template.update(sql,
                metodoPago.getNombre(),
                metodoPago.getDescripcion(),
                metodoPago.isEstado());
    }

    @Override
    public int actualizar(MetodoPago metodoPago) {

        String sql = "CALL usp_actualizar_metodo_pago(?,?,?,?)";

        return template.update(sql,
                metodoPago.getIdMetodoPago(),
                metodoPago.getNombre(),
                metodoPago.getDescripcion(),
                metodoPago.isEstado());
    }

    @Override
    public int eliminar(int id) {

        String sql = "CALL usp_eliminar_metodo_pago(?)";

        return template.update(sql, id);
    }

}