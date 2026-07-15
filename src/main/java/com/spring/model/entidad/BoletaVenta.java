package com.spring.model.entidad;

import java.util.Date;

public class BoletaVenta {

    private int idBoleta;
    private String cliente;
    private Date fecha;
    private String metodoPago;
    private double total;

    public BoletaVenta() {
    }

    public BoletaVenta(int idBoleta, String cliente, Date fecha, String metodoPago, double total) {
        this.idBoleta = idBoleta;
        this.cliente = cliente;
        this.fecha = fecha;
        this.metodoPago = metodoPago;
        this.total = total;
    }

    public int getIdBoleta() {
        return idBoleta;
    }

    public void setIdBoleta(int idBoleta) {
        this.idBoleta = idBoleta;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}