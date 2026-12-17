/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;


public class MVenta implements Serializable {

    private static final long serialVersionUID = 1L;
 
    
    private int idVenta;
    private LocalDate fecha;
    private String cliente;
    private ArrayList<MDetalleVenta> detalle;
    private double total;

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public ArrayList<MDetalleVenta> getDetalle() {
        return detalle;
    }

    public void setDetalle(ArrayList<MDetalleVenta> detalle) {
        this.detalle = detalle;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }


    
}
