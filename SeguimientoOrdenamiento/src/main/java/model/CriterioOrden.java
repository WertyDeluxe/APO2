package model;

import java.util.Comparator;

public interface CriterioOrden extends Comparator<Jugador> {
    TipoOrden tipo();

}
