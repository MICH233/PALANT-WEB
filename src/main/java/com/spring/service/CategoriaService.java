package com.spring.service;

import java.util.List;
import com.spring.model.entidad.Categoria;

public interface CategoriaService {

    List<Categoria> listar();

    Categoria buscar(int id);

    int guardar(Categoria categoria);

    int actualizar(Categoria categoria);

    int eliminar(int id);

}