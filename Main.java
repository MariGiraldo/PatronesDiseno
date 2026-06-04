import Patos.Pato;
import Patos.TipoPatos.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Pato Mallard ===");
        Pato mallard = new PatoMallard();
        mallard.dibujar();
        mallard.emprenderVuelo();
        mallard.hacerQuack();
        mallard.nadar();

        System.out.println("\n=== Pato de Hule ===");
        Pato hule = new PatoDeHule();
        hule.dibujar();
        hule.emprenderVuelo();
        hule.hacerQuack();

        System.out.println("\n=== Pato de Casa ===");
        Pato casa = new PatoDeCasa();
        casa.dibujar();
        casa.emprenderVuelo();
        casa.hacerQuack();
    }
}