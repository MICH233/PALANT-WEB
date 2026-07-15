package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Cliente;

@Repository
public class ClienteDaoImpl implements IClienteDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<Cliente> listar() {

        String sql = "CALL usp_listar_cliente()";

        return template.query(sql,
                BeanPropertyRowMapper.newInstance(Cliente.class));
    }

    @Override
    public Cliente buscar(int id) {

        String sql = "CALL usp_buscar_cliente(?)";

        return template.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(Cliente.class),
                id);

    }

    @Override
    public int guardar(Cliente cliente) {

        String sql = "CALL usp_insertar_cliente(?,?,?,?,?,?,?,?,?)";

        return template.update(sql,

                cliente.getTipoDocumento(),
                cliente.getNumeroDocumento(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getTelefono(),
                cliente.getCorreo(),
                cliente.getDireccion(),
                cliente.getDistrito(),
                cliente.getProvincia());

    }

    @Override
    public int actualizar(Cliente cliente) {

        String sql = "CALL usp_actualizar_cliente(?,?,?,?,?,?,?,?,?,?)";

        return template.update(sql,

                cliente.getIdCliente(),
                cliente.getTipoDocumento(),
                cliente.getNumeroDocumento(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getTelefono(),
                cliente.getCorreo(),
                cliente.getDireccion(),
                cliente.getDistrito(),
                cliente.getProvincia());

    }

    @Override
    public int eliminar(int id) {

        String sql = "CALL usp_eliminar_cliente(?)";

        return template.update(sql, id);

    }

}