package com.spring.model.dao;

import java.util.List;
import com.spring.model.entidad.Producto;

public interface IProductoDao {

    List<Producto> listar();

    Producto buscar(int id);

    int guardar(Producto producto);

    int actualizar(Producto producto);

    int eliminar(int id);

    int contar();
    
}