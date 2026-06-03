package Comportamientos;

public class Chillido implements ComportamientoGraznido{
    @Override
    public void quack() {
        System.out.println("Chillido: Quack! Quack!");
        System.out.println("Sonido de pato producido por un pito");
    }
}
