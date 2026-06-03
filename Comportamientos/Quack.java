package Comportamientos;

public class Quack implements ComportamientoGraznido{
    @Override
    public void quack() {
        System.out.println("¡Quack! ¡Quack!"); 
        System.out.println("Sonido Normal de un Pato"); 
    }    
}
