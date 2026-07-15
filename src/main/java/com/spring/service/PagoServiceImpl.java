package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.model.dao.IPagoDao;
import com.spring.model.entidad.Pago;

@Service
public class PagoServiceImpl implements PagoService {

    @Autowired
    private IPagoDao dao;

    @Override
    public List<Pago> listar() {
        return dao.listar();
    }

    @Override
    public Pago buscar(int id) {
        return dao.buscar(id);
    }

    @Override
    public int guardar(Pago pago) {
        return dao.guardar(pago);
    }

    @Override
    public int actualizar(Pago pago) {
        return dao.actualizar(pago);
    }

    @Override
    public int eliminar(int id) {
        return dao.eliminar(id);
    }

	@Override
	public double totalVentas() {
		// TODO Auto-generated method stub
		return 0;
	}

}