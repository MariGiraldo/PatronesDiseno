package Patos;

import Comportamientos.Graznido.ComportamientoDeGraznido;
import Comportamientos.Vuelo.ComportamientoDeVuelo;
import java.util.HashMap;

public abstract class Pato {

    // Atributos
    private ComportamientoDeVuelo comportamientoDeVuelo;
    private ComportamientoDeGraznido comportamientoDeGraznido;

    //Diccionarios para almacenar los comportamientos disponibles
    protected HashMap<String, ComportamientoDeVuelo> tipoVuelo;
    protected HashMap<String, ComportamientoDeGraznido> tipoGraznido;

    // Constructor
    public Pato() {
        tipoVuelo = new HashMap<>();
        tipoGraznido = new HashMap<>();
    }

    protected void establecerComportamientoDeVuelo (String tipo){
        ComportamientoDeVuelo elegido = tipoVuelo.get(tipo);
        if (elegido != null) {
            this.comportamientoDeVuelo = elegido;
        } else {
            System.out.println("Comportamiento de vuelo no encontrado: " + tipo);
        }
    }

    protected void establecerComportamientoDeGraznido (String tipo){
        ComportamientoDeGraznido elegido = tipoGraznido.get(tipo);
        if (elegido != null) {
            this.comportamientoDeGraznido = elegido;
        } else {
            System.out.println("Comportamiento de graznido no encontrado: " + tipo);
        }
    }

    public void emprenderVuelo(){
        comportamientoDeVuelo.volar();
    }

    public void hacerQuack(){
        comportamientoDeGraznido.quack();
    }

    public void nadar(){
        System.out.println("Estoy nadando");
     }
    
    public abstract void dibujar();
   
}