package org.jcastaneda.pooclasesabstractas.mamiferos;

public class Perro extends Canino{

    private final int fuerzaMordida;

    public Perro(String habitat, float altura, float largo, float peso, String color, float tamanioColmillos, int fuerzaMordida) {
        super(habitat, altura, largo, peso, color, tamanioColmillos);
        this.fuerzaMordida = fuerzaMordida;
    }

    @Override
    public String comer() {
        return "El perro está comiendo con sus colmillos de " + tamanioColmillos + " cm.";
    }

    @Override
    public String dormir() {
        return "El perro está durmiendo en su cama.";
    }

    @Override
    public String correr() {
        return "El perro está corriendo con una fuerza de mordida de " + fuerzaMordida + " N.";
    }

    @Override
    public String comunicarse() {
        return "El perro está ladrando.";
    }
    
}
