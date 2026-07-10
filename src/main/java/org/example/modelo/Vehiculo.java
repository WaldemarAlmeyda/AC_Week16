package org.example.modelo;

public abstract class Vehiculo {
    protected String placa;
    protected String modelo;
    protected String marca;
    protected int anio;
    protected double costoAlquiler;
    protected boolean alquilado;

    public Vehiculo(String placa, String modelo, String marca,
                    int anio, double costoAlquiler) {

        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.anio = anio;
        this.costoAlquiler = costoAlquiler;
        this.alquilado = false;
    }

    public abstract String tipoVehiculo();

    public String getPlaca() {
        return placa;
    }

    public double getCostoAlquiler() {
        return costoAlquiler;
    }

    public boolean isAlquilado() {
        return alquilado;
    }

    public void setAlquilado(boolean alquilado) {
        this.alquilado = alquilado;
    }

    @Override
    public String toString() {

        return tipoVehiculo()
                + " | " + placa
                + " | " + marca
                + " | " + modelo
                + " | " + anio
                + " | S/" + costoAlquiler
                + " | " + (alquilado ? "ALQUILADO" : "DISPONIBLE");
    }
}
