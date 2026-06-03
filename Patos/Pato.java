package Patos;

import java.util.ArrayList;
import java.util.List;
import Comportamientos.ComportamientoGraznido;
import Comportamientos.ComportamientoVuelo;

public abstract class Pato {

    //Listas de comportamientos
    protected List<ComportamientoVuelo> comportamientosVuelo;
    protected List<ComportamientoGraznido> comportamientosGraznido;

    private ComportamientoVuelo vuelo;
    private ComportamientoGraznido graznido;

    public Pato() {
        comportamientosVuelo = new ArrayList<>();
        comportamientosGraznido = new ArrayList<>();
    }
     // Método para que las subclases configuren sus listas
    protected abstract void inicializarComportamientos();
    
    public void emprenderVuelo() {
    vuelo.volar();
    }

    public void hacerQuack() {
        graznido.quack();
    }

    //Establecer cual comportamiento esta activo
    public void establecerComportamientoVuelo(int indice){
        if (indice >= 0 && indice < comportamientosVuelo.size()) {
            this.vuelo = comportamientosVuelo.get(indice);
        } 
    }

    //Establecer cual comportamiento de graznido esta activo
    public void establecerComportamientoGraznido(int indice){
        if (indice >= 0 && indice < comportamientosGraznido.size()) {
            this.graznido = comportamientosGraznido.get(indice);
        }
    }

    public void nadar (){
        System.out.println("El pato está nadando.");
    }

    public abstract void dibujar();
}
