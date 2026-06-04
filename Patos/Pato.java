package Patos;

import Comportamientos.Vuelo.ComportamientoDeVuelo;
import Comportamientos.Vuelo.VolarConAlas;
import Comportamientos.Vuelo.SinVuelo;
import Comportamientos.Vuelo.VueloConQuesitos;

import Comportamientos.Graznido.ComportamientoDeGraznido;
import Comportamientos.Graznido.Quack;
import Comportamientos.Graznido.Mudo;
import Comportamientos.Graznido.Chillido;
import Comportamientos.Graznido.FuckYouMen;

import java.util.HashMap;
import java.util.Map;


public abstract class Pato {

    // Atributos
    protected ComportamientoDeVuelo tipoVuelo;
    protected ComportamientoDeGraznido tipoGraznido;

    //Diccionarios para almacenar los comportamientos disponibles
    Map<String, ComportamientoDeVuelo> ComportamientoDeVuelo = new HashMap<>();
    Map<String, ComportamientoDeGraznido> ComportamientoDeGraznido = new HashMap<>();


    // Constructor
    public Pato() {
        // Se registran TODOS los comportamientos posibles aquí
        ComportamientoDeVuelo.put("volarConAlas", new VolarConAlas());
        ComportamientoDeVuelo.put("sinVuelo", new SinVuelo());
        ComportamientoDeVuelo.put("vueloConQuesitos", new VueloConQuesitos());

        ComportamientoDeGraznido.put("quack", new Quack());
        ComportamientoDeGraznido.put("mudo", new Mudo());
        ComportamientoDeGraznido.put("chillido", new Chillido());
        ComportamientoDeGraznido.put("FuckYouMen", new FuckYouMen());

    }

    protected void establecerComportamientoDeVuelo (String tipo){
        this.tipoVuelo = ComportamientoDeVuelo.get(tipo);
    }

    protected void establecerComportamientoDeGraznido (String tipo){
        this.tipoGraznido = ComportamientoDeGraznido.get(tipo);
    }

    public void emprenderVuelo(){
        tipoVuelo.volar();
    }

    public void hacerQuack(){
        this.tipoGraznido.quack();
    }

    public void nadar(){
        System.out.println("Estoy nadando");
     }
    
    public abstract void dibujar();
   
}