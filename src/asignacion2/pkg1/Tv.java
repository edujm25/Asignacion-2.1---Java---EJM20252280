package asignacion2.pkg1;
/**
 *
 * @author Edwis Jimenez
 */
public class Tv {
    String marca;
    String modelo;
    String resolucion;
    int pulgadas;
    int volumen;
    boolean encendido;
        
    public void encender() {
        System.out.println("La TV se esta encendiendo...");
    }
    
    public void apagar() {
        System.out.println("La TV se esta apagando...");
    }
    
    public void subirVolumen() {
        System.out.println("Subiendo el volumen...");
    }
    
    public void bajarVolumen() {
        System.out.println("Bajando el volumen...");
    }
}
