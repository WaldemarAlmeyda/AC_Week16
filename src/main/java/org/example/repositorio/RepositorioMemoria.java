package org.example.repositorio;

import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria<T> implements Repositorio<T> {
    private List<T> lista = new ArrayList<>();

    @Override
    public void agregar(T objeto) {
        lista.add(objeto);
    }

    @Override
    public List<T> listar() {
        return lista;
    }
}
