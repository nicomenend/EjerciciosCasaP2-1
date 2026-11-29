package org.example;

public class AnalizadorCampanias {
    private Campania[] campanias;

    public AnalizadorCampanias(Campania[] campanias) {
        this.campanias = campanias;
    }

    public int contarActivas() {
        int contador = 0;
        for (int i = 0; i < campanias.length; i++) {
            if (campanias[i].isActiva()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (int i = 0; i < campanias.length; i++) {
            total += campanias[i].getPresupuesto();
        }
        return total;
    }

    public Campania buscarPorNombre(String nombre) {
        for (int i = 0; i < campanias.length; i++) {
            if (campanias[i].getNombre().equals(nombre)) {
                return campanias[i];
            }
        }
        return null;
    }

    public String listarCampanias() {
        String lista = "";
        for (int i = 0; i < campanias.length; i++) {
            lista += campanias[i].mostrarInformacion() + "\n";
        }
        return lista;
    }
}