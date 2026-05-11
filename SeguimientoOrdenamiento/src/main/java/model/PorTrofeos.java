package model;

public class PorTrofeos implements CriterioOrden{
    @Override
    public TipoOrden tipo(){
        return TipoOrden.INSERCION;
    }

    @Override
    public int compare(Jugador a, Jugador b){
        int c = Integer.compare(b.getTrofeos(), a.getTrofeos());
        if(c!=0)
            return c;
        c = Integer.compare(b.getVictoriasTorneo(), a.getVictoriasTorneo());
        if(c!=0)
            return c;

        return Integer.compare(b.getVictoriasTotales(), a.getVictoriasTotales());
    }
}
