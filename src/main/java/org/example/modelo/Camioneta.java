package org.example.modelo;

public class Camioneta extends Vehiculo {
    public Camioneta(String placa, String modelo,
                     String marca, int anio,
                     double costoAlquiler) {

        super(placa, modelo, marca, anio, costoAlquiler);
    }

    @Override
    public String tipoVehiculo() {
        return "Camioneta";
    }
}
