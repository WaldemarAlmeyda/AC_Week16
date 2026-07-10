package org.example;

import org.example.modelo.Auto;
import org.example.modelo.Camioneta;
import org.example.modelo.Cliente;
import org.example.servicio.ServicioAlquiler;

import java.time.LocalDate;

public class Main {
    static void main() {
        ServicioAlquiler servicio = new ServicioAlquiler();

        servicio.agregarVehiculo(
                new Auto("ABC123",
                         "Corolla",
                         "Toyota",
                         2022,
                         120));

        servicio.agregarVehiculo(
                new Camioneta("XYZ456",
                              "Hilux",
                              "Toyota",
                              2023,
                              180));

        Cliente cliente =
                new Cliente("Juan Perez",
                            "74256318");

        servicio.alquilar(
                "ABC123",
                cliente,
                LocalDate.now(),
                LocalDate.now().plusDays(5));

        System.out.println("\nVehículos disponibles:");

        servicio.disponibles();

        servicio.reporteIngresos();
    }
}
