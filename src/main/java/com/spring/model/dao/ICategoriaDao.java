package com.spring.model.dao;

import java.util.List;
import com.spring.model.entidad.Categoria;

public interface ICategoriaDao {

    List<Categoria> listar();

    Categoria buscar(int id);

    int guardar(Categoria categoria);

    int actualizar(Categoria categoria);

    int eliminar(int id);

}