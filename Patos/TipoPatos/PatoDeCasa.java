package Patos.TipoPatos;

import Patos.Pato;

public class PatoDeCasa extends Pato {
    
    public PatoDeCasa(){

        dibujar();
        establecerComportamientoDeVuelo("sinVuelo");
        establecerComportamientoDeGraznido("mudo");
        hacerQuack();
        emprenderVuelo();
        nadar();
        
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato de casa");
    }
}
