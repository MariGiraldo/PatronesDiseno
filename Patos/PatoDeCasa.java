package Patos;

import Comportamientos.SinVuelo;
import Comportamientos.Mudo;

public class PatoDeCasa extends Pato {
    
    public PatoDeCasa(){
        super();
         inicializarComportamientos();
        establecerComportamientoVuelo(0);
        establecerComportamientoGraznido(0);
    }
    @Override
    protected void inicializarComportamientos() {
        comportamientosVuelo.add(new SinVuelo());
        comportamientosGraznido.add(new Mudo()); // pato decorativo → mudo
    }

     @Override
    public void dibujar() {
        System.out.println("Soy un Pato de Casa");
    }

}
