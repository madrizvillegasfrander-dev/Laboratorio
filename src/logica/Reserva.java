/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.time.LocalDate;

/**
 *
 * @author Student
 */
public class Reserva {
    private int numReserva;
    private LocalDate fechaReserva;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private int cantDias;
    private int precioDia;
    private double Impuestos;
    private double total;

    public Reserva(int numReserva, LocalDate fechaReserva, Cliente cliente, Vehiculo vehiculo, int cantDias, int precioDia, double Impuestos, double total) {
        this.numReserva = numReserva;
        this.fechaReserva = fechaReserva;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.cantDias = cantDias;
        this.precioDia = precioDia;
        this.Impuestos = Impuestos;
        this.total = total;
    }

    public Reserva() {
    }

    public int getNumReserva() {
        return numReserva;
    }

    public void setNumReserva(int numReserva) {
        this.numReserva = numReserva;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public int getCantDias() {
        return cantDias;
    }

    public void setCantDias(int cantDias) {
        this.cantDias = cantDias;
    }

    public int getPrecioDia() {
        return precioDia;
    }

    public void setPrecioDia(int precioDia) {
        this.precioDia = precioDia;
    }

    public double getImpuestos() {
        return Impuestos;
    }

    public void setImpuestos(double Impuestos) {
        this.Impuestos = Impuestos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    
}
