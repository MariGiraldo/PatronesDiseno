package Patos.TipoPatos;

import Patos.Pato;

public class PatoMallard extends Pato {
    
    public PatoMallard(){

        dibujar();
        establecerComportamientoDeVuelo("volarConAlas");
        establecerComportamientoDeGraznido("quack");
        hacerQuack();
        emprenderVuelo();
        nadar();

    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato mallard");
    }
}
