package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IClienteDao;
import com.spring.model.entidad.Cliente;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private IClienteDao dao;

    @Override
    public List<Cliente> listar() {
        return dao.listar();
    }

    @Override
    public Cliente buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(Cliente cliente) {
        return dao.guardar(cliente);
    }

    @Override
    public int actualizar(Cliente cliente) {
        return dao.actualizar(cliente);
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