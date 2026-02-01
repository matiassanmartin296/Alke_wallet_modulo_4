package com.example.alkewallet.domain;

public class GastosDomain {
    private String nombre;        // Nombre del contacto o lugar
    private String fecha;         // Fecha de la transacción
    private double cantidad;      // Cantidad de dinero
    private int imagenId;         // ID de la imagen
    private boolean esIngreso;    // true = ingreso, false = gasto

    // Constructor
    public GastosDomain(String nombre, String fecha, double cantidad, int imagenId, boolean esIngreso) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.imagenId = imagenId;
        this.esIngreso = esIngreso;
    }

    // Getters (para obtener los datos)
    public String getNombre() {
        return nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public double getCantidad() {
        return cantidad;
    }

    public int getImagenId() {
        return imagenId;
    }

    public boolean isEsIngreso() {
        return esIngreso;
    }
}