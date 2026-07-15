package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.ICategoriaDao;
import com.spring.model.entidad.Categoria;

@Service
public class CategoriaServiceImpl implements CategoriaService{

    @Autowired
    private ICategoriaDao dao;

    @Override
    public List<Categoria> listar() {
        return dao.listar();
    }

    @Override
    public Categoria buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(Categoria categoria) {
        return dao.guardar(categoria);
    }

    @Override
    public int actualizar(Categoria categoria) {
        return dao.actualizar(categoria);
    }

    @Override
    public int eliminar(int id) {
        return dao.eliminar(id);
    }

}