package org.example.servicio;

import org.example.modelo.Alquiler;
import org.example.modelo.Cliente;
import org.example.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServicioAlquiler {
    private List<Vehiculo> vehiculos = new ArrayList<>();

    private List<Alquiler> alquileres = new ArrayList<>();

    private double ingresos = 0;

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public void alquilar(String placa,
                         Cliente cliente,
                         LocalDate ingreso,
                         LocalDate devolucion) {

        Vehiculo v = vehiculos.stream()
                .filter(x -> x.getPlaca().equalsIgnoreCase(placa))
                .findFirst()
                .orElse(null);

        if (v == null) {

            System.out.println("Vehículo inexistente");
            return;

        }

        if (v.isAlquilado()) {

            System.out.println("Ya está alquilado");
            return;

        }

        v.setAlquilado(true);

        Alquiler a = new Alquiler(v,
                                  cliente,
                                  ingreso,
                                  devolucion);

        alquileres.add(a);

        ingresos += a.calcularPago();

    }

    public void devolver(String placa) {

        vehiculos.stream()
                .filter(v -> v.getPlaca().equalsIgnoreCase(placa))
                .findFirst()
                .ifPresent(v -> v.setAlquilado(false));

    }

    public void disponibles() {

        vehiculos.stream()
                .filter(v -> !v.isAlquilado())
                .forEach(System.out::println);

    }

    public void reporteIngresos() {

        System.out.println("Ingresos: S/" + ingresos);

    }
}
