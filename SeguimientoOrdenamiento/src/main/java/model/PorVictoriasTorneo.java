package model;

public class PorVictoriasTorneo implements CriterioOrden{
    @Override
    public TipoOrden tipo(){
        return TipoOrden.BURBUJA;
    }

    @Override
    public int compare(Jugador a, Jugador b){
        int c = Integer.compare(b.getVictoriasTorneo(), a.getVictoriasTorneo());
        if(c!=0)
            return c;
        c = Integer.compare(b.getVictoriasTotales(), a.getVictoriasTotales());
        if(c!=0)
            return c;

        return Integer.compare(b.getTrofeos(), a.getTrofeos());
    }
}
