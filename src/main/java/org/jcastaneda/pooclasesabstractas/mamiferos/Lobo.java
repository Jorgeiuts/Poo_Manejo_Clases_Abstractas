package org.jcastaneda.pooclasesabstractas.mamiferos;

public class Lobo extends Canino{

    private final int numCamada;
    private final String especieLobo;

    public Lobo(int numCamada, String especieLobo, String habitat, float altura, float largo,  float peso, float tamanioColmillos, String color){
        super(habitat, altura, largo, peso, color, tamanioColmillos);
        this.numCamada = numCamada;
        this.especieLobo = especieLobo;
    }

    @Override
    public String comer() {
        return "El lobo " + especieLobo + " está comiendo con sus grandes colmillos de " + tamanioColmillos + " cm.";
    }

    @Override
    public String dormir() {
        return "El lobo " + especieLobo + " está durmiendo";
    }

    @Override
    public String correr() {
        return "El lobo corre junto a su manada de " + numCamada;
    }

    @Override
    public String comunicarse() {
        return "El lobo " + especieLobo + " está aullando";
    }

}
