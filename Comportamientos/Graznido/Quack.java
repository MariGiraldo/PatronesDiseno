package Comportamientos.Graznido;

public class Quack implements ComportamientoDeGraznido{
    @Override
    public void quack() {
        System.out.println("¡Quack! ¡Quack!"); 
        System.out.println("Sonido Normal de un Pato"); 
    }    
}
