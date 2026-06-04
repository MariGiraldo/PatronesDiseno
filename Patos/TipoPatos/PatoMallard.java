package Patos.TipoPatos;

import Comportamientos.Vuelo.VolarConAlas;
import Comportamientos.Graznido.Quack;
import Patos.Pato;

public class PatoMallard extends Pato {
    
    public PatoMallard(){
        //inicializa los HashMaps
        super();

        //Llenar diccionario de comportamientos
        tipoVuelo.put("volarConAlas", new VolarConAlas());
        tipoGraznido.put("quack", new Quack());

        establecerComportamientoDeVuelo("volarConAlas");
        establecerComportamientoDeGraznido("quack");

    }

    @Override
    public void dibujar() {
        System.out.println("Soy un pato mallard");
    }
}
