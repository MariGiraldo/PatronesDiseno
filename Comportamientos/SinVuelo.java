package Comportamientos;

public class SinVuelo implements ComportamientoVuelo {
    @Override
    public void volar() {
        System.out.println("No puedo volar.");
    }
    
}
