package model;

public class Jugador {
    private String nombre;
    private int nivelRey;
    private int trofeos;
    private int copas;
    private int coronas;
    private int cartasDesbloqueadas;
    private int victoriasTotales;
    private int victoriasTorneo;

    public Jugador(String nombre, int nivelRey, int trofeos, int copas, int coronas, int cartasDesbloqueadas, int victoriasTotales, int victoriasTorneo) {
        this.nombre = nombre;
        this.nivelRey = nivelRey;
        this.trofeos = trofeos;
        this.copas = copas;
        this.coronas = coronas;
        this.cartasDesbloqueadas = cartasDesbloqueadas;
        this.victoriasTotales = victoriasTotales;
        this.victoriasTorneo = victoriasTorneo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivelRey() {
        return nivelRey;
    }

    public int getTrofeos() {
        return trofeos;
    }

    public int getCopas() {
        return copas;
    }

    public int getCoronas() {
        return coronas;
    }

    public int getCartasDesbloqueadas() {
        return cartasDesbloqueadas;
    }

    public int getVictoriasTotales() {
        return victoriasTotales;
    }

    public int getVictoriasTorneo() {
        return victoriasTorneo;
    }

    public String aLineaTxt(){
        String linea = nombre + ";" + nivelRey + ";" + trofeos + ";" + copas + ";" + coronas
                + ";" + cartasDesbloqueadas + ";" + victoriasTotales + ";" + victoriasTorneo;
        String resultado = linea;
        return resultado;
    }

    public static Jugador desdeLineaTxt(String linea){
        String[] p = linea.split(";");
        if(p.length != 8) throw new RuntimeException("Linea Invalida: " + linea);

        String nom = p[0];
        int niv = Integer.parseInt(p[1]);
        int tro = Integer.parseInt(p[2]);
        int cop = Integer.parseInt(p[3]);
        int cor = Integer.parseInt(p[4]);
        int cart = Integer.parseInt(p[5]);
        int victoriasTot = Integer.parseInt(p[6]);
        int victoriasTor = Integer.parseInt(p[7]);
        return new Jugador(nom, niv, tro, cop, cor, cart, victoriasTot, victoriasTor);
    }

    private static int parseEntero(String s){
        try{
            return Integer.parseInt(s);
        } catch (Exception e){
            return 0;
        }
    }
}
