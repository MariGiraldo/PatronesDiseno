package Patos.TipoPatos;

import Comportamientos.Vuelo.SinVuelo;
import Patos.Pato;
import Comportamientos.Graznido.Chillido;

public class PatoDeHule extends Pato {
    
    public PatoDeHule(){
        super();
        
        tipoVuelo.put("sinVuelo", new SinVuelo());
        tipoGraznido.put("chillido", new Chillido());

        establecerComportamientoDeVuelo("sinVuelo");
        establecerComportamientoDeGraznido("chillido");
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato de hule");
    }
}
