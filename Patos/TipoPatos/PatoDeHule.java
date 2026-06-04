package Patos.TipoPatos;

import Patos.Pato;

public class PatoDeHule extends Pato {
    
    public PatoDeHule(){

        dibujar();
        establecerComportamientoDeVuelo("sinVuelo");
        establecerComportamientoDeGraznido("chillido");
        hacerQuack();
        emprenderVuelo();
        nadar();
    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato de hule");
    }
}
