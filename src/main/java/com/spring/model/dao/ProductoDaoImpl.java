package com.spring.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.entidad.Producto;

@Repository
public class ProductoDaoImpl implements IProductoDao{

    @Autowired
    private JdbcTemplate template;

    @Override
    public List<Producto> listar() {

        String sql="CALL usp_listar_producto()";

        List<Producto> lista=template.query(sql,
                BeanPropertyRowMapper.newInstance(Producto.class));

        return lista;
    }

    @Override
    public Producto buscar(int id) {

        String sql="CALL usp_buscar_producto(?)";

        return template.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(Producto.class),
                id);

    }

    @Override
    public int guardar(Producto producto) {

        String sql="CALL usp_insertar_producto(?,?,?,?,?,?,?,?)";

        return template.update(sql,

                producto.getIdCategoria(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getGenero(),
                producto.getTalla(),
                producto.getPrecioUnitario(),
                producto.getStockActual(),
                producto.getImagen());

    }

    @Override
    public int actualizar(Producto producto) {

        String sql="CALL usp_actualizar_producto(?,?,?,?,?,?,?,?,?)";

        return template.update(sql,

                producto.getIdProducto(),
                producto.getIdCategoria(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getGenero(),
                producto.getTalla(),
                producto.getPrecioUnitario(),
                producto.getStockActual(),
                producto.getImagen());

    }

    @Override
    public int eliminar(int id) {

        String sql="CALL usp_eliminar_producto(?)";

        return template.update(sql,id);

    }
    @Override
    public int contar() {

        String sql = "SELECT COUNT(*) FROM producto";

        return template.queryForObject(sql, Integer.class);

    }
}