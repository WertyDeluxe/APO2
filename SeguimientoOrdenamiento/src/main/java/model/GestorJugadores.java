package model;

import java.util.ArrayList;
import java.util.List;

public class GestorJugadores {

    private List<Jugador> jugadores;
    private ArchivoTxt archivo;
    private Ordenador ord;

    public GestorJugadores() {
        this.jugadores = new ArrayList<>();
        this.archivo = new ArchivoTxt();
        this.ord = new Ordenador();
    }

    public void cargar(String ruta) {
        List<Jugador> tmp = archivo.leer(ruta);
        this.jugadores.clear();
        for (int i = 0; i < tmp.size(); i++) {
            this.jugadores.add(tmp.get(i));
        }
    }

    public void guardar(String ruta) {
        archivo.escribir(ruta, this.jugadores);
    }

    // Orden predeterminado (por trofeos)
    public void ordenarPredeterminado() {
        CriterioOrden c = new PorTrofeos();
        ord.ordenar(jugadores, c);
    }

    public void ordenarPorTrofeos() {
        CriterioOrden c = new PorTrofeos();
        ord.ordenar(jugadores, c);
    }

    public void ordenarPorVictoriasTorneo() {
        CriterioOrden c = new PorVictoriasTorneo();
        ord.ordenar(jugadores, c);
    }

    public void ordenarPorNivel() {
        CriterioOrden c = new PorNivel();
        ord.ordenar(jugadores, c);
    }

    public String topComoTexto(int n) {
        StringBuilder sb = new StringBuilder();
        int limite = Math.min(n, jugadores.size());

        sb.append(String.format("%-3s %-20s %8s %7s %9s %6s%n",
                "#", "Nombre", "Trofeos", "V.Tor", "V.Total", "Nivel"));

        for (int i = 0; i < limite; i++) {
            Jugador j = jugadores.get(i);
            String nom = j.getNombre();
            int t = j.getTrofeos();
            int vt = j.getVictoriasTorneo();
            int vtt = j.getVictoriasTotales();
            int niv = j.getNivelRey();

            sb.append(String.format("%-3d %-20s %8d %7d %9d %6d%n",
                    (i + 1), nom, t, vt, vtt, niv));
        }
        return sb.toString();
    }
}
