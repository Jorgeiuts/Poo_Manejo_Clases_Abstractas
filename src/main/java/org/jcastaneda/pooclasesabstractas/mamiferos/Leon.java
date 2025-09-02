package org.jcastaneda.pooclasesabstractas.mamiferos;

public class Leon extends Felino {

    private final int manada;
    private final float potenciaDeRugido;

    public Leon(String habitat, float altura, float largo, float peso, float tamanioGarras, int velocidad, int manada, float potenciaDeRugido){
        super(habitat, altura, largo, peso, tamanioGarras, velocidad);
        this.manada = manada;
        this.potenciaDeRugido = potenciaDeRugido;
    }

    public int getManada(){
        return manada;
    }

    public float getPotenciaDeRugido(){
        return potenciaDeRugido;
    }

    @Override
    public String comer() {
        return "El leon come junto a su grupo de " + manada + " leones en su manada" ;
    }

    @Override
    public String dormir() {
        return "El leon durmiendo en la selva esta";
    }

    @Override
    public String correr() {
        return "El leon corre a una velocidad de " + getVelocidad() + " km/h";
    }

    @Override
    public String comunicarse() {
        return "El leon ruge con una potencia de " + potenciaDeRugido + " decibeles";
    }

}
