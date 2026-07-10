package org.example.modelo;

public class Auto extends Vehiculo{
    public Auto(String placa, String modelo, String marca,
                int anio, double costoAlquiler) {

        super(placa, modelo, marca, anio, costoAlquiler);
    }

    @Override
    public String tipoVehiculo() {
        return "Auto";
    }
}
