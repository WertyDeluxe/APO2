package model;

public class PorNivel implements CriterioOrden{
    @Override
    public TipoOrden tipo() {
        return TipoOrden.SELECCION;
    }

    @Override
    public int compare(Jugador a, Jugador b){
        int c = Integer.compare(b.getNivelRey(), a.getNivelRey());
        if(c!=0)
            return c;
        c = Integer.compare(b.getTrofeos(), a.getTrofeos());
        if(c!=0)
            return c;

        return Integer.compare(b.getVictoriasTotales(), a.getVictoriasTotales());
    }
}
