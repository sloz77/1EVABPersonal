package org.example;

import java.util.ArrayList;
import java.util.List;

public class CumpleRepo {

    private List<cumpleAgenda> lista = new ArrayList<>();

    public List<cumpleAgenda> getLista() {
        return lista;
    }

    public void addCumple(cumpleAgenda cumple) {
        lista.add(cumple);
    }

    public cumpleAgenda BuscarPorNombre(String nombre) {
        for (cumpleAgenda c : lista) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<cumpleAgenda> BuscarPorDia(int dia) {
        List<cumpleAgenda> resultado = new ArrayList<>();
        for (cumpleAgenda c : lista) {
            if (c.getDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        cumpleAgenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}
