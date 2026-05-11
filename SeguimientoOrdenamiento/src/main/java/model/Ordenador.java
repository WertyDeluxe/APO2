package model;
import java.util.List;

public class Ordenador {
    public void ordenar(List<Jugador> datos, CriterioOrden criterio){
        if(datos==null || criterio==null || datos.size() <2)
            return;

        TipoOrden t = criterio.tipo();

        //Me ayuda a ver el flujo
        TipoOrden tipoElegido = t;

        if(tipoElegido == TipoOrden.BURBUJA){
            ordenarBurbuja(datos, criterio);
        } else if (tipoElegido == TipoOrden.SELECCION) {
            ordenarSeleccion(datos, criterio);
        } else {
            ordenarInsercion(datos, criterio);
        }
    }

    private void ordenarBurbuja(List<Jugador> a, CriterioOrden cmp){
        boolean huboIntercambio = true;
        int n = a.size();
        while (huboIntercambio){
            huboIntercambio = false;
            for(int i=0; i<n-1; i++){
                Jugador x = a.get(i);
                Jugador y = a.get(i+1);
                if(cmp.compare(x,y)>0){
                    a.set(i,y);
                    a.set(i+1,x);
                    huboIntercambio = true;
                }
            }
            n--;
        }
    }
    private void ordenarSeleccion(List<Jugador> a, CriterioOrden cmp){
        int n = a.size();
        for(int i=0; i<n-1; i++){
            int posMejor = i;
            for(int j=i+1; j<n; j++){
                if(cmp.compare(a.get(j),a.get(posMejor))<0){
                    posMejor = j;
                }
            }
            if(posMejor!=i){
                Jugador temp = a.get(i);
                a.set(i, a.get(posMejor));
                a.set(posMejor,temp);
            }
        }
    }

    private void ordenarInsercion(List<Jugador> a, CriterioOrden cmp){
        for(int i= 1; i < a.size(); i++){
            Jugador key = a.get(i);
            int j = i-1;
            while(j>=0 && cmp.compare(a.get(j), key)>0){
                a.set(j+1, a.get(j));
                j--;
            }
            a.set(j+1, key);
        }
    }
}
