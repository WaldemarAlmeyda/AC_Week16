package org.example.repositorio;

import java.util.List;

public interface Repositorio<T> {
    void agregar(T objeto);

    List<T> listar();
}
