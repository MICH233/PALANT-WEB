package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Pago;

@Repository
public class PagoDaoImpl implements IPagoDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<Pago> listar() {

        String sql = "CALL usp_listar_pago()";

        return template.query(sql,
                BeanPropertyRowMapper.newInstance(Pago.class));

    }

    @Override
    public Pago buscar(int id) {

        String sql = "CALL usp_buscar_pago(?)";

        return template.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(Pago.class),
                id);

    }

    @Override
    public int guardar(Pago pago) {

        String sql = "CALL usp_insertar_pago(?,?,?,?,?)";

        return template.update(sql,

                pago.getIdPedido(),
                pago.getMetodoPago(),
                pago.getMonto(),
                pago.getEstadoPago(),
                pago.getComprobante());

    }

    @Override
    public int actualizar(Pago pago) {

        String sql = "CALL usp_actualizar_pago(?,?,?,?,?,?)";

        return template.update(sql,

                pago.getIdPago(),
                pago.getIdPedido(),
                pago.getMetodoPago(),
                pago.getMonto(),
                pago.getEstadoPago(),
                pago.getComprobante());

    }

    @Override
    public int eliminar(int id) {

        String sql = "CALL usp_eliminar_pago(?)";

        return template.update(sql, id);

    }

}