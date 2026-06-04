package Patos.TipoPatos;

import Comportamientos.Vuelo.VolarConAlas;
import Comportamientos.Graznido.Quack;
import Patos.Pato;

public class PatoMandarin extends Pato {
    
    public PatoMandarin(){
        super();
        
        tipoVuelo.put("volarConAlas", new VolarConAlas());
        tipoGraznido.put("quack", new Quack());

        establecerComportamientoDeVuelo("volarConAlas");
        establecerComportamientoDeGraznido("quack");

    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato mandarin");
    }
}
