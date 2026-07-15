package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Pedido;

@Repository
public class PedidoDaoImpl implements IPedidoDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<Pedido> listar() {

        String sql="CALL usp_listar_pedido()";

        return template.query(sql,
                BeanPropertyRowMapper.newInstance(Pedido.class));

    }

    @Override
    public Pedido buscar(int id) {

        String sql="CALL usp_buscar_pedido(?)";

        return template.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(Pedido.class),
                id);

    }

    @Override
    public int guardar(Pedido pedido) {

        String sql="CALL usp_insertar_pedido(?,?,?,?)";

        return template.update(sql,

                pedido.getIdCliente(),
                pedido.getFechaPedido(),
                pedido.getTotal(),
                pedido.getEstado());

    }

    @Override
    public int actualizar(Pedido pedido) {

        String sql="CALL usp_actualizar_pedido(?,?,?,?,?)";

        return template.update(sql,

                pedido.getIdPedido(),
                pedido.getIdCliente(),
                pedido.getFechaPedido(),
                pedido.getTotal(),
                pedido.getEstado());

    }

    @Override
    public int eliminar(int id) {

        String sql="CALL usp_eliminar_pedido(?)";

        return template.update(sql,id);

    }

}