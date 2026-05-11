package ui;

import model.GestorJugadores;

public class Main {
    public static void main(String[] args) {
        String rutaEntrada = "jugadores.txt";
        String rutaSalida  = "salida.txt";

        GestorJugadores gestor = new GestorJugadores();

        // 1) Cargar desde el txt
        gestor.cargar(rutaEntrada);

        // 2) Ordenar
        gestor.ordenarPredeterminado();
        // gestor.ordenarPorVictoriasTorneo();
        // gestor.ordenarPorNivel();

        // 3) Mostrar top 10
        System.out.println("=== TOP 10 ===");
        System.out.println(gestor.topComoTexto(10));

        // 4) Guardar de nuevo en txt
        gestor.guardar(rutaSalida);
        System.out.println("Listo. Guardado en: " + rutaSalida);
    }
}
