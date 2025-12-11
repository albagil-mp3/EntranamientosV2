package com.example.entreamientosv2.models;

public class Entrenamiento {
    private String nombre;
    private String descripcion;
    private String iconoAsset;

    public Entrenamiento(String nombre, String descripcion, String iconoAsset) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.iconoAsset = iconoAsset;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getIconoAsset() { return iconoAsset; }
}

