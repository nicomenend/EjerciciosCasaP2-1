package org.example;

public class Main {
    public static void main(String[] args) {
        Campania[] campanias = new Campania[5];
        campanias[0] = new Campania("Verano", "Instagram", 500, true);
        campanias[1] = new Campania("Navidad", "Facebook", 800, true);
        campanias[2] = new Campania("Regreso a clases", "TikTok", 350, false);
        campanias[3] = new Campania("Black Friday", "Google", 1000, true);
        campanias[4] = new Campania("San Valentín", "YouTube", 450, false);

        AnalizadorCampanias analizador = new AnalizadorCampanias(campanias);

        System.out.println("Campañas activas: " + analizador.contarActivas());
        System.out.println("Presupuesto total: $" + analizador.calcularPresupuestoTotal());

        Campania encontrada = analizador.buscarPorNombre("Navidad");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarInformacion());
        } else {
            System.out.println("Campaña no encontrada");
        }

        Campania inexistente = analizador.buscarPorNombre("Carnaval");
        if (inexistente != null) {
            System.out.println("Encontrada: " + inexistente.mostrarInformacion());
        } else {
            System.out.println("Campaña no encontrada");
        }

        System.out.println("Lista de campañas:");
        System.out.println(analizador.listarCampanias());
    }
}