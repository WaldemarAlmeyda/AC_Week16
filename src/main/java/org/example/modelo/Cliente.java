package org.example.modelo;

public class Cliente extends Persona{
    public Cliente(String nombre, String dni) {
        super(nombre, dni);
    }

    @Override
    public String toString() {
        return nombre + " - " + dni;
    }
}
