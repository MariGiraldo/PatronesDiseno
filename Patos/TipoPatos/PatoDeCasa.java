package Patos.TipoPatos;

import Comportamientos.Vuelo.SinVuelo;
import Patos.Pato;
import Comportamientos.Graznido.Mudo;

public class PatoDeCasa extends Pato {
    
    public PatoDeCasa(){
        super();
        
        tipoVuelo.put("sinVuelo", new SinVuelo());
        tipoGraznido.put("mudo", new Mudo());

        establecerComportamientoDeVuelo("sinVuelo");
        establecerComportamientoDeGraznido("mudo");

    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato de casa");
    }
}
