package asignacion2.pkg1;
/**
 * @author Edwis Jimenez
 */
public class Prueba {
    public static void main(String[] args) {
        Tv tv1 = new Tv();
        Tv tv2 = new Tv();
        Tv tv3 = new Tv();
        
        tv1.marca = "Samsung";
        tv1.modelo = "Class Full HD F6000 2025";
        tv1.resolucion = "1080p";
        tv1.pulgadas = 40;
        tv1.volumen = 20;
        
        tv2.marca = "Roku";
        tv2.modelo = "Select";
        tv2.resolucion = "4K";
        tv2.pulgadas = 50;
        tv2.volumen = 40;
        
        tv3.marca = "LG";
        tv3.modelo = "evo AI";
        tv3.resolucion = "4K";
        tv3.pulgadas = 83;
        tv3.volumen = 35;
        
        System.out.println("===TV 1===");
        System.out.println("Marca: " + tv1.marca);
        System.out.println("Modelo: " + tv1.modelo);
        System.out.println("Resolucion: " + tv1.resolucion);
        System.out.println("Pulgadas: " + tv1.pulgadas);
        System.out.println("Volumen: " + tv1.volumen);
        tv1.encender();
        tv1.subirVolumen();
        tv1.bajarVolumen();
        tv1.apagar();
        
        System.out.println("");
        System.out.println("===TV 2===");
        System.out.println("Marca: " + tv2.marca);
        System.out.println("Modelo: " + tv2.modelo);
        System.out.println("Resolucion: " + tv2.resolucion);
        System.out.println("Pulgadas: " + tv2.pulgadas);
        System.out.println("Volumen: " + tv2.volumen);
        tv2.encender();
        tv2.subirVolumen();
        tv2.bajarVolumen();
        tv2.apagar();
        
        System.out.println("");
        System.out.println("===TV 3===");
        System.out.println("Marca: " + tv3.marca);
        System.out.println("Modelo: " + tv3.modelo);
        System.out.println("Resolucion: " + tv3.resolucion);
        System.out.println("Pulgadas: " + tv3.pulgadas);
        System.out.println("Volumen: " + tv3.volumen);
        tv3.encender();
        tv3.subirVolumen();
        tv3.bajarVolumen();
        tv3.apagar();
    }
}
