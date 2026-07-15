package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IPedidoDao;
import com.spring.model.entidad.Pedido;

@Service
public class  PedidoServiceImpl implements PedidoService {

    @Autowired
    private IPedidoDao dao;

    @Override
    public List<Pedido> listar() {
        return dao.listar();
    }

    @Override
    public Pedido buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(Pedido pedido) {
        return dao.guardar(pedido);
    }

    @Override
    public int actualizar(Pedido pedido) {
        return dao.actualizar(pedido);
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