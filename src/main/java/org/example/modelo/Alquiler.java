package org.example.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alquiler {
    private Vehiculo vehiculo;
    private Cliente cliente;
    private LocalDate fechaIngreso;
    private LocalDate fechaDevolucion;

    public Alquiler(Vehiculo vehiculo,
                    Cliente cliente,
                    LocalDate fechaIngreso,
                    LocalDate fechaDevolucion) {

        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.fechaIngreso = fechaIngreso;
        this.fechaDevolucion = fechaDevolucion;
    }

    public double calcularPago() {

        long dias = ChronoUnit.DAYS.between(
                fechaIngreso,
                fechaDevolucion);

        if (dias == 0)
            dias = 1;

        return dias * vehiculo.getCostoAlquiler();
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    @Override
    public String toString() {

        return cliente
                + " -> "
                + vehiculo.getPlaca()
                + " | Pago S/"
                + calcularPago();

    }

}
