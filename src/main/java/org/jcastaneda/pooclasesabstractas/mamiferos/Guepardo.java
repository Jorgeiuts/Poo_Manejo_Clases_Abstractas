package org.jcastaneda.pooclasesabstractas.mamiferos;

public class Guepardo extends Felino {

    public Guepardo(String habitat, float altura, float largo, float peso, float tamanioGarras, int velocidad){
        super(habitat, altura, largo, peso, tamanioGarras, velocidad);
    }

    @Override
    public String comer() {
        return "El guepardo caza para poder comer";
    }

    @Override
    public String dormir() {
        return "El guepardo se encuentra durmiendo";
    }

    @Override
    public String correr() {
        return "El guepardo corre a una velocidad de " + velocidad + " km/h";
    }

    @Override
    public String comunicarse() {
        return "El guepardo emite sonidos guturales y maullidos";
    }

}
