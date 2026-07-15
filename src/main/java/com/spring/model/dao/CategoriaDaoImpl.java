package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Categoria;

@Repository
public class CategoriaDaoImpl implements ICategoriaDao {

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<Categoria> listar() {

        String sql = "CALL usp_listar_categoria()";

        List<Categoria> lista = template.query(
                sql,
                BeanPropertyRowMapper.newInstance(Categoria.class));

        return lista;
    }

    @Override
    public Categoria buscar(int id) {

        String sql = "CALL usp_buscar_categoria(?)";

        return template.queryForObject(
                sql,
                BeanPropertyRowMapper.newInstance(Categoria.class),
                id);
    }

    @Override
    public int guardar(Categoria categoria) {

        String sql = "CALL usp_insertar_categoria(?,?)";

        return template.update(
                sql,
                categoria.getNombre(),
                categoria.getDescripcion());

    }

    @Override
    public int actualizar(Categoria categoria) {

        String sql = "CALL usp_actualizar_categoria(?,?,?)";

        return template.update(
                sql,
                categoria.getIdCategoria(),
                categoria.getNombre(),
                categoria.getDescripcion());

    }

    @Override
    public int eliminar(int id) {

        String sql = "CALL usp_eliminar_categoria(?)";

        return template.update(sql, id);

    }

}