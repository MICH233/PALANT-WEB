package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IProductoDao;
import com.spring.model.entidad.Producto;

@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    private IProductoDao dao;

    @Override
    public List<Producto> listar() {
        return dao.listar();
    }

    @Override
    public Producto buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(Producto producto) {
        return dao.guardar(producto);
    }

    @Override
    public int actualizar(Producto producto) {
        return dao.actualizar(producto);
    }

    @Override
    public int eliminar(int id) {
        return dao.eliminar(id);
    }

	@Override
	public int contar() {
		// TODO Auto-generated method stub
		return 0;
	}

}