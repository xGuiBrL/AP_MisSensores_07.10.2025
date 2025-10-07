package com.example.ac_missensores_07102025;

import android.hardware.Sensor;

public class SensorItem {
    private String nombre;
    private String tipo;
    private String fabricante;
    private float rango;
    private float potencia;

    public SensorItem(Sensor sensor) {
        this.nombre = sensor.getName();
        this.tipo = String.valueOf(sensor.getType());
        this.fabricante = sensor.getVendor();
        this.rango = sensor.getMaximumRange();
        this.potencia = sensor.getPower();
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getFabricante() { return fabricante; }
    public float getRango() { return rango; }
    public float getPotencia() { return potencia; }
}
