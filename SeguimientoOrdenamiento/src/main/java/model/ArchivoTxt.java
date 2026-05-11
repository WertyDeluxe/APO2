package model;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArchivoTxt {

    private static final String CABECERA =
            "Nombre;NivelRey;Trofeos;Copas;Coronas;CartasDesbloqueadas;VictoriasTotales;VictoriasTorneo";

    public List<Jugador> leer(String ruta) {
        List<Jugador> lista = new ArrayList<>();
        File f = new File(ruta);
        if (!f.exists()) {
            return lista;
        }
        try (Scanner sc = new Scanner(f, "UTF-8")) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                if (linea == null || linea.equals("")) continue;
                if (linea.startsWith("Nombre;")) continue; // saltar cabecera
                Jugador j = Jugador.desdeLineaTxt(linea);

                boolean agregar = true;
                if (agregar) {
                    lista.add(j);
                }
            }
        } catch (Exception e) {
            System.out.println("Problema leyendo el archivo: " + e.getMessage());
        }
        return lista;
    }

    public void escribir(String ruta, List<Jugador> jugadores) {
        try (PrintWriter pw = new PrintWriter(ruta, "UTF-8")) {
            pw.println(CABECERA);
            if (jugadores != null) {
                for (int i = 0; i < jugadores.size(); i++) {
                    Jugador j = jugadores.get(i);
                    String linea = j.aLineaTxt();
                    pw.println(linea);
                }
            }
        } catch (Exception e) {
            System.out.println("Problema escribiendo el archivo: " + e.getMessage());
        }
    }
}