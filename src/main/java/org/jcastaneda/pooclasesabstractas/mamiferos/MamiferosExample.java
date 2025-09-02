package org.jcastaneda.pooclasesabstractas.mamiferos;

/**
 *
 * @author jorgeiuts
 */
public class MamiferosExample {

    public static void main(String[] args) {

        Mamifero[] mamiferos = new Mamifero[6];

        Mamifero leon = new Leon("Sabana", 1.2f, 2.5f, 190.5f, 3.5f, 80, 15, 114);
        Mamifero tigre = new Tigre("Selva", 1.1f, 2.4f, 220.0f, "Bengala", 4.0f, 65);
        Mamifero lobo = new Lobo(3, "Gris", "Nieve", 50.0f, 80.0f, 100.0f, 60.0f, "Gris");
        Mamifero perro = new Perro("Chihuahua", 1.0f, 0.3f, 5.0f, "Cafe", 12.0f, 30);
        Mamifero tigreSiberiano = new Tigre("Rusia", 1.1f, 2.4f, 220.0f, "Siberiano", 4.0f, 65);
        Mamifero guepardo = new Guepardo("Sabana", 1.0f, 1.5f, 72.0f, 2.0f, 120);

        mamiferos[0] = leon;
        mamiferos[1] = tigre;
        mamiferos[2] = lobo;
        mamiferos[3] = perro;
        mamiferos[4] = tigreSiberiano;
        mamiferos[5] = guepardo;

        for(Mamifero mamifero : mamiferos){
            System.out.println(mamifero.comer());
            System.out.println(mamifero.dormir());
            System.out.println(mamifero.correr());
            System.out.println(mamifero.comunicarse());
        }

    }
}
