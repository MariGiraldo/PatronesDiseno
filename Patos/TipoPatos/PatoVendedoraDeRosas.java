package Patos.TipoPatos;

import Patos.Pato;

public class PatoVendedoraDeRosas extends Pato{

    public PatoVendedoraDeRosas(){

        dibujar();
        establecerComportamientoDeVuelo("vueloConQuesitos");
        establecerComportamientoDeGraznido("FuckYouMen");
        hacerQuack();
        emprenderVuelo();
        nadar();

    }

    @Override
    public void dibujar() {
        System.out.println("Fuckyou men gonorrea");
    }
}
