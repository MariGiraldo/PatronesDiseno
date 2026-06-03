package Patos;

import Comportamientos.SinVuelo;
import Comportamientos.Chillido;

public class PatoDeHule extends Pato {
    
    public PatoDeHule(){
        super();
        inicializarComportamientos();
        establecerComportamientoVuelo(0);
        establecerComportamientoGraznido(0);
    }

    @Override
    protected void inicializarComportamientos(){
        comportamientosVuelo.add(new SinVuelo());
        comportamientosGraznido.add(new Chillido());
    }

    @Override
    public void dibujar(){
        System.out.println("Soy un pato de hule");
    }
}
