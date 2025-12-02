package org.example;

import java.util.ArrayList;
import java.util.List;

public class CumpleRepo {

    private List<CumpleAgenda> lista = new ArrayList<>();

    public List<CumpleAgenda> getLista() {
        return lista;
    }

    public void addCumple(CumpleAgenda cumple) {
        lista.add(cumple);
    }

    public CumpleAgenda BuscarPorNombre(String nombre) {
        for (CumpleAgenda c : lista) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<CumpleAgenda> BuscarPorDia(int dia) {
        List<CumpleAgenda> resultado = new ArrayList<>();
        for (CumpleAgenda c : lista) {
            if (c.getDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        CumpleAgenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            lista.remove(encontrado);
            return true;
        }
        return false;
    }
}
