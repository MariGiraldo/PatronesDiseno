package Comportamientos.Vuelo;

public class SinVuelo implements ComportamientoDeVuelo {
    @Override
    public void volar() {
        System.out.println("No puedo volar.");
    }
    
}
