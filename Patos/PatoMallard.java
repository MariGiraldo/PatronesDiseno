package Patos;

import Comportamientos.VolarConAlas;
import Comportamientos.Quack;

public class PatoMallard extends Pato {
    
    public PatoMallard(){
        super();
        inicializarComportamientos();
        //Usar comportamientos de cada lista
        establecerComportamientoVuelo(0);
        establecerComportamientoGraznido(0);
    }

    @Override
    protected void inicializarComportamientos(){
        comportamientosVuelo.add(new VolarConAlas());
        comportamientosGraznido.add(new Quack());
    }
    @Override
    public void dibujar(){
        System.out.println("Soy un pato mallard");
    }
}
