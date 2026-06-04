package Patos.TipoPatos;

import Patos.Pato;

public class PatoMandarin extends Pato {
    
    public PatoMandarin(){

        dibujar();
        establecerComportamientoDeVuelo("volarConAlas");
        establecerComportamientoDeGraznido("quack");
        hacerQuack();
        emprenderVuelo();
        nadar();

    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato mandarin");
    }
}
